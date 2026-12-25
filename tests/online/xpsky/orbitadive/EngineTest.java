package online.xpsky.orbitadive;
import org.json.*;
import java.nio.charset.StandardCharsets;
public final class EngineTest {
 static int n;static void check(boolean ok,String m){n++;if(!ok)throw new AssertionError(m);}
 interface Throwing{void run()throws Exception;}
 static void bad(Throwing f)throws Exception{n++;try{f.run();throw new AssertionError("Expected rejection");}catch(IllegalArgumentException|JSONException expected){}}
 public static void main(String[] args)throws Exception{
  byte[] audio=new byte[32044];byte[] jpg=new byte[]{1,2,3};String cf="1234567890abcdef1234567890abcdef";
  check(Catalog.VISION.length==12,"vision parity");check(Catalog.STT.length==12,"stt parity");
  for(int i=1;i<=9;i++){String[] models=Catalog.sttModels(i);for(String m:models){if(m.equals("flux-general-multi"))continue;if(m.isEmpty())m="mock-model";Engine.Req r=Engine.speechRequest(i,m,"fake",cf,audio);check(r.url.startsWith("https://"),"secure stt "+i);check(r.body.length>0,"body "+i);check(r.headers.containsKey("Authorization")||r.headers.containsKey("x-goog-api-key"),"auth "+i);}}
  for(int i=1;i<=10;i++){String m=Catalog.visionModels(i)[0];if(m.isEmpty())m="mock-model";String ext=i==6?cf:i==10?"https://example.test/v1":"";Engine.Req r=Engine.visionRequest(i,m,"fake",ext,"console/chat-completions","clique em exemplo",jpg);check(r.url.startsWith("https://"),"secure vision "+i);check(new String(r.body,StandardCharsets.UTF_8).contains("AQID"),"image "+i);}
  for(String protocol:new String[]{"console/chat-completions","go/responses","console/messages","go/generate-content"}){Engine.Req r=Engine.visionRequest(9,"example-model","fake","",protocol,"tap",jpg);check(r.url.startsWith("https://opencode.ai/inference"),"OpenCode");check(new JSONObject(new String(r.body,StandardCharsets.UTF_8)).length()>0,"body protocol");}
  check(Engine.visionText(new JSONObject("{\"choices\":[{\"message\":{\"content\":\"{\\\"id\\\":1}\"},\"finish_reason\":\"stop\"}]}")).equals("{\"id\":1}"),"chat");
  check(Engine.visionText(new JSONObject("{\"content\":[{\"type\":\"text\",\"text\":\"ok\"}]}")).equals("ok"),"anthropic");
  check(Engine.visionText(new JSONObject("{\"status\":\"completed\",\"output\":[{\"type\":\"message\",\"content\":[{\"type\":\"output_text\",\"text\":\"ok\"}]}]}")).equals("ok"),"responses");
  check(Engine.visionText(new JSONObject("{\"candidates\":[{\"finishReason\":\"STOP\",\"content\":{\"parts\":[{\"text\":\"secret-thought\",\"thought\":true},{\"text\":\"ok\"}]}}]}")).equals("ok"),"gemini");
  check(Engine.visionText(new JSONObject("{\"success\":true,\"result\":{\"answer\":\"ok\"}}")).equals("ok"),"moondream");
  check(Engine.speechText(9,new JSONObject("{\"results\":{\"channels\":[{\"alternatives\":[{\"transcript\":\"abra YouTube\"}]}]}}")).equals("abra YouTube"),"nova");
  check(Engine.speechText(3,new JSONObject("{\"status\":\"completed\",\"steps\":[{\"type\":\"model_output\",\"content\":[{\"type\":\"text\",\"text\":\"oi\"}]}]}")).equals("oi"),"gemini transcript");
  check(Engine.speechText(4,new JSONObject("{\"success\":true,\"result\":{\"text\":\"oi\"}}")).equals("oi"),"cf transcript");
  check(Engine.parseTarget("{\"id\":2}",false,2).id==2,"id");check(Engine.parseTarget("{\"x\":500,\"y\":200}",true,2).id==-1,"coordinate");
  bad(()->Engine.parseTarget("{\"id\":3}",false,2));bad(()->Engine.parseTarget("{\"id\":1,\"op\":\"shell\"}",true,2));bad(()->Engine.parseTarget("{\"x\":500,\"y\":200}",false,2));bad(()->Engine.parseTarget("{\"x\":1001,\"y\":5}",true,2));bad(()->Engine.parseTarget("{\"id\":1.5}",true,2));bad(()->Engine.parseTarget("{\"id\":\"1\"}",true,2));bad(()->Engine.visionRequest(10,"m","k","http://evil.test","", "hi",jpg));bad(()->Engine.visionRequest(10,"m","k","https://user:pwd@example.test","", "hi",jpg));bad(()->Engine.visionRequest(6,"m","k","invalid","", "hi",jpg));bad(()->Engine.speechRequest(1,"model","",cf,audio));bad(()->Engine.speechRequest(1,"m","k",cf,new byte[1]));
  System.out.println("OK "+n+" contract checks (mocked provider payloads, no API calls)");
 }
}
