package online.xpsky.orbitadive;
import java.io.*;import org.json.*;
final class LatencyUiTest{
 static int n;static void ok(boolean t,String m){n++;if(!t)throw new AssertionError(m);}
 static short[] wave(int amplitude){short[] a=new short[VoiceEndpoint.FRAME];for(int i=0;i<a.length;i++)a[i]=(short)Math.round(amplitude*Math.sin(i*2*Math.PI*200/16000));return a;}
 static VoiceEndpoint.Decision feed(VoiceEndpoint v,int amplitude,int count,ByteArrayOutputStream b){VoiceEndpoint.Decision d=VoiceEndpoint.Decision.WAIT;for(int i=0;i<count;i++){short[] a=wave(amplitude);for(short x:a){b.write(x&255);b.write(x>>8&255);}d=v.accept(a,a.length);if(d==VoiceEndpoint.Decision.END||d==VoiceEndpoint.Decision.EMPTY)break;}return d;}
 static JSONObject req(int p,String model,int lvl)throws Exception{return new JSONObject(new String(Engine.visionRequest(p,model,"fake",p==6?"1234567890abcdef1234567890abcdef":"https://example.test/v1","console/chat-completions","buscar",null,lvl).body,java.nio.charset.StandardCharsets.UTF_8));}
 public static void main(String[] a)throws Exception{
  ByteArrayOutputStream b=new ByteArrayOutputStream();VoiceEndpoint v=new VoiceEndpoint(700,true);
  ok(feed(v,0,15,b)==VoiceEndpoint.Decision.WAIT,"initial wait");ok(feed(v,1000,25,b)==VoiceEndpoint.Decision.SPEECH,"voice detected");ok(feed(v,0,20,b)==VoiceEndpoint.Decision.SPEECH,"pause preserved");ok(feed(v,800,15,b)==VoiceEndpoint.Decision.SPEECH,"speech resumes");ok(feed(v,0,34,b)==VoiceEndpoint.Decision.SPEECH,"not premature");ok(feed(v,0,1,b)==VoiceEndpoint.Decision.END,"700 ms auto-end");ok(v.hasSpeech()&&v.tailMs()==700,"end time");byte[] clipped=v.clip(b.toByteArray());ok(clipped.length>=6400&&clipped.length<b.size(),"trim leading and trailing");
  v=new VoiceEndpoint(500,true);b.reset();ok(feed(v,1200,20,b)==VoiceEndpoint.Decision.SPEECH,"fast voice");ok(feed(v,0,25,b)==VoiceEndpoint.Decision.END,"500ms");
  v=new VoiceEndpoint(1100,true);b.reset();feed(v,1200,20,b);ok(feed(v,0,54,b)==VoiceEndpoint.Decision.SPEECH,"longer pause");ok(feed(v,0,1,b)==VoiceEndpoint.Decision.END,"1100ms");
  v=new VoiceEndpoint(700,true);b.reset();ok(feed(v,25,210,b)==VoiceEndpoint.Decision.EMPTY,"no speech");ok(v.clip(b.toByteArray()).length==0,"silence no request");
  v=new VoiceEndpoint(700,true);b.reset();feed(v,0,20,b);feed(v,30000,1,b);ok(feed(v,0,210,b)==VoiceEndpoint.Decision.EMPTY,"impulse ignored");
  v=new VoiceEndpoint(700,false);b.reset();feed(v,800,20,b);ok(feed(v,0,90,b)==VoiceEndpoint.Decision.SPEECH,"manual keeps recording");ok(v.hasSpeech(),"manual valid");
  ok(OverlayPosition.clamp(-50,100)==0&&OverlayPosition.clamp(200,100)==100,"drag clamp");ok(OverlayPosition.fromFraction(5000,400)==200,"position scales rotation");ok(OverlayPosition.fraction(200,400)==5000,"saved position");ok(OverlayPosition.fraction(1,0)==0,"zero space");ok(OverlayPosition.fromFraction(15000,500)==500,"invalid fraction bounded");
  ok(req(1,"gpt-5.6-luna",2).getJSONObject("reasoning").getString("effort").equals("medium"),"medium for Luna");ok(req(1,"gpt-5.6-luna",3).getJSONObject("reasoning").getString("effort").equals("high"),"high for Luna");ok(!req(1,"gpt-4o-mini",3).has("reasoning"),"no unsupported reasoning");ok(req(3,"anthropic/claude-haiku-5.5",2).getJSONObject("reasoning").getString("effort").equals("medium"),"OpenRouter");ok(req(2,"claude-haiku-5-5",3).getJSONObject("output_config").getString("effort").equals("high"),"Anthropic");ok(req(5,"qwen/qwen3.8-27b",1).getString("reasoning_effort").equals("low"),"Groq");ok(req(4,"gemini-3.1-flash-lite",2).getString("reasoning_effort").equals("medium"),"Gemini Flash");ok(!req(7,"command-a-vision-07-2025",3).has("reasoning_effort"),"unsupported omitted");
  JSONObject plan=Engine.j("model","gpt-5.6-luna");Reasoning.apply(plan,11,"gpt-5.6-luna","responses",2);ok(plan.getJSONObject("reasoning").getString("effort").equals("medium")&&!plan.has("max_output_tokens"),"plan reasoning");
  System.out.println("OK "+n+" endpoint, drag and reasoning checks (synthetic audio, no live API)");
 }
}
