package online.xpsky.orbitadive;
import java.text.Normalizer;
import java.util.Locale;
/** Ephemeral text only: no storage, no network, not a touch target. */
final class TranscriptCaption {
 static final long TTL_MS=3500;
 static String text(String raw,boolean protectedScreen){
  if(raw==null||raw.trim().isEmpty())return "";
  String clean=raw.replaceAll("\\s+"," ").replaceAll("\\p{C}","").trim();
  String n=Normalizer.normalize(clean.toLowerCase(Locale.ROOT),Normalizer.Form.NFD).replaceAll("\\p{M}","");
  if(protectedScreen||n.matches(".*(senha|password|passcode|codigo de verificacao|cvv|pin code|api key|chave api|chave de api|token de acesso).*"))return "Fala recebida";
  int count=clean.codePointCount(0,clean.length());return count>150?clean.substring(0,clean.offsetByCodePoints(0,147))+"…":clean;
 }
 static int[] place(int bx,int by,int bubble,int w,int h,int screenW,int screenH,int gap,int top){
  int left=bx-gap-w,right=bx+bubble+gap,center=by+(bubble-h)/2;
  int x,y;
  if(left>=gap){x=left;y=center;}
  else if(right+w<=screenW-gap){x=right;y=center;}
  else{x=bx+(bubble-w)/2;y=by+bubble+gap;if(y+h>screenH-gap)y=by-gap-h;}
  return new int[]{Math.max(0,Math.min(x,Math.max(0,screenW-w))),Math.max(top,Math.min(y,Math.max(top,screenH-h-gap)))};
 }
}
