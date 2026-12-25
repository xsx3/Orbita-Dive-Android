package online.xpsky.orbitadive;
import org.json.*;
final class VisionSummaryTest{
 public static void main(String[] args)throws Exception{
 int n=0;for(String s:new String[]{"testar visão","ler tela","o que tem na tela","descreva a tela"}){if(!VisionSummary.requested(s)||!SpeechIntent.recognized(s))throw new AssertionError(s);n++;}
 if(!VisionSummary.parse("{\"description\":\"Uma barra de endereço e três abas.\"}").contains("barra de endereço"))throw new AssertionError();n++;
 try{VisionSummary.parse("{\"id\":1}");throw new AssertionError("must not execute target");}catch(JSONException expected){}n++;
 JSONObject b=new JSONObject(new String(Engine.visionRequest(1,"gpt-5.6-luna","fake","","console/chat-completions","descreva",new byte[]{1,2,3},2,VisionSummary.INSTRUCTIONS).body,java.nio.charset.StandardCharsets.UTF_8));if(!b.getString("instructions").equals(VisionSummary.INSTRUCTIONS)||!b.toString().contains("input_image"))throw new AssertionError("image and description request");n++;
 LatestSpeechQueue<String> q=new LatestSpeechQueue<>(2);q.offer("a");q.offer("b");q.offer("c");q.reset();if(q.running()!=0||!q.offer("d"))throw new AssertionError("reset");n++;
 System.out.println("OK "+n+" visual readback and queue reset checks");
 }
}
