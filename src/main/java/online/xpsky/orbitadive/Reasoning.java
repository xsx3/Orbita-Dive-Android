package online.xpsky.orbitadive;
import org.json.*;
final class Reasoning{
 static final String[] LABELS={"Mínimo","Baixo","Médio (recomendado)","Alto","Máximo"};
 static int level(int n){return Math.max(0,Math.min(4,n));}
 static String simple(int n){return new String[]{"low","low","medium","high","high"}[level(n)];}
 static String openai(String m,int n){m=m.toLowerCase(java.util.Locale.ROOT);n=level(n);if(m.startsWith("gpt-4")||m.startsWith("gpt-3")||m.contains("chat-latest"))return null;if(!m.startsWith("gpt-5")&&!m.startsWith("gpt-6")&&!m.startsWith("o1")&&!m.startsWith("o3")&&!m.startsWith("o4")&&!m.contains("luna")&&!m.contains("terra"))return null;if(m.equals("gpt-5-pro")||m.startsWith("gpt-5-pro-"))return "high";if(m.equals("gpt-5")||m.startsWith("gpt-5-"))return new String[]{"minimal","low","medium","high","high"}[n];if(m.contains("luna"))return new String[]{"none","low","medium","high","high"}[n];if(m.startsWith("gpt-5.1")||m.startsWith("o"))return new String[]{"low","low","medium","high","high"}[n];return new String[]{"none","low","medium","high","xhigh"}[n];}
 static boolean anthropic(String m){return m.contains("claude-5")||m.contains("claude-4.6")||m.matches(".*claude-(opus|sonnet|haiku)-(4-[6-9]|5-).*");}
 static boolean gemini(String m){return m.contains("gemini-3")||m.contains("gemini-2.5");}
 static String google(String m,int n){if(m.contains("gemini-3")&&m.contains("pro"))return n<=1?"low":"high";return simple(n);}
 static void apply(JSONObject body,int provider,String model,String mode,int n)throws JSONException{
  String m=model.toLowerCase(java.util.Locale.ROOT);n=level(n);int budget=n<=1?1536:n==2?4096:8192;
  if(mode.equals("responses")&&(provider==1||provider==11||provider==9)){String e=openai(m,n);if(e!=null){body.put("reasoning",Engine.j("effort",e));if(provider!=11)body.put("max_output_tokens",budget);}return;}
  if(mode.equals("messages")){if(anthropic(m)){body.put("output_config",Engine.j("effort",n==4?"max":simple(n)));body.put("max_tokens",budget);}return;}
  if(mode.equals("gemini")&&gemini(m)){JSONObject g=body.getJSONObject("generationConfig");g.put("maxOutputTokens",budget);if(m.contains("gemini-3"))g.put("thinkingConfig",Engine.j("thinkingLevel",google(m,n).toUpperCase(java.util.Locale.ROOT)));else g.put("thinkingConfig",Engine.j("thinkingBudget",n<=1?512:n==2?2048:4096));return;}
  if(provider==3&&(m.contains("gemini")||m.contains("claude")||m.contains("qwen")||m.contains("gpt-5")||m.contains("gpt-6")||m.contains("deepseek"))){body.put("reasoning",Engine.j("effort",simple(n)));body.put("max_tokens",budget);return;}
  if(provider==4&&gemini(m)){body.put("reasoning_effort",google(m,n));body.remove("max_tokens");return;}
  if(provider==5&&m.contains("qwen3.8")){body.put("reasoning_effort",n==0?"none":simple(n));body.remove("max_tokens");body.put("max_completion_tokens",budget);return;}
  if(provider==6&&m.contains("qwen")){body.put("reasoning_effort",n<=2?"low":"high");body.remove("max_tokens");body.put("max_completion_tokens",budget);return;}
  if(provider==6&&m.contains("gemma")){body.put("chat_template_kwargs",Engine.j("enable_thinking",n>=2));body.remove("max_tokens");body.put("max_completion_tokens",budget);return;}
  if(provider==10){if(n>0)body.put("reasoning_effort",simple(n));body.put("max_tokens",budget);}
 }
}
