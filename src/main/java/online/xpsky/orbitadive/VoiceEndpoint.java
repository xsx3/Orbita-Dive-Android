package online.xpsky.orbitadive;
import java.util.Arrays;
/** Sample-driven, conservative local endpointing. Never sends an empty capture. */
final class VoiceEndpoint {
 static final int RATE=16000, FRAME=320, START_MS=100, MIN_VOICE_MS=140, PRE=3840, TAIL=3200, NO_SPEECH=4200;
 enum Decision{WAIT,SPEECH,END,EMPTY}
 final int silenceMs, noSpeechMs; final boolean automatic;
 int samples, candidate, candidateStart=-1, first=-1, last=-1, voicedSamples; double noise=55;
 VoiceEndpoint(int silenceMs,boolean automatic){this(silenceMs,automatic,NO_SPEECH);}
 VoiceEndpoint(int silenceMs,boolean automatic,int noSpeechMs){this.noSpeechMs=noSpeechMs;this.silenceMs=Math.max(450,Math.min(1600,silenceMs));this.automatic=automatic;}
 Decision accept(short[] pcm,int n){if(n<=0)return Decision.WAIT;double sum=0,sq=0;int peak=0;for(int i=0;i<n;i++){int v=pcm[i];sum+=v;sq+=(double)v*v;peak=Math.max(peak,Math.abs(v));}
  double avg=sum/n,rms=Math.sqrt(Math.max(0,sq/n-avg*avg));int begin=samples;samples+=n;double threshold=first<0?Math.max(95,noise*2.45+20):Math.max(75,noise*1.65+15);boolean voice=rms>=threshold&&peak>=130;
  if(voice){if(candidate==0)candidateStart=begin;candidate+=n;if(first>=0||candidate>=RATE*START_MS/1000){if(first<0){first=candidateStart;voicedSamples=candidate;}else voicedSamples+=n;last=samples;}}
  else{candidate=0;candidateStart=-1;if(first<0)noise=Math.max(25,Math.min(550,noise*.96+rms*.04));}
  if(first<0)return samples>=RATE*noSpeechMs/1000?Decision.EMPTY:Decision.WAIT;
  if(automatic&&last>=0&&(samples-last)>=RATE*silenceMs/1000){return voicedSamples>=RATE*MIN_VOICE_MS/1000?Decision.END:Decision.EMPTY;}
  return Decision.SPEECH;
 }
 boolean hasSpeech(){return first>=0&&voicedSamples>=RATE*MIN_VOICE_MS/1000;}
 int tailMs(){return last<0?0:Math.max(0,(samples-last)*1000/RATE);}
 byte[] clip(byte[] raw){if(!hasSpeech())return new byte[0];int start=Math.max(0,first-PRE)*2,end=Math.min(raw.length,Math.max(last+TAIL,first+3200)*2);if(end<=start)return new byte[0];byte[] cut=Arrays.copyOfRange(raw,start,end);if(cut.length<6400)cut=Arrays.copyOf(cut,6400);return normalize(cut);}
 /** Mild gain for quiet valid speech, never normalize silence into a command. */
 static byte[] normalize(byte[] raw){if(raw.length<2)return raw;int peak=0;double sq=0;for(int i=0;i+1<raw.length;i+=2){int v=(short)((raw[i]&255)|raw[i+1]<<8);peak=Math.max(peak,Math.abs(v));sq+=(double)v*v;}double rms=Math.sqrt(sq/(raw.length/2.0));if(peak<130||rms<20)return raw;double gain=Math.min(3.0,Math.min(8000.0/peak,1200.0/rms));if(gain<=1.08)return raw;byte[] out=raw.clone();for(int i=0;i+1<out.length;i+=2){int v=(short)((raw[i]&255)|raw[i+1]<<8);int scaled=(int)Math.round(v*gain);scaled=Math.max(-32768,Math.min(32767,scaled));out[i]=(byte)scaled;out[i+1]=(byte)(scaled>>8);}return out;}
}
