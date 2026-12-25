package online.xpsky.orbitadive;
final class Catalog {
 static final String[] VISION={"Automático (seleção explícita)","OpenAI","Anthropic","OpenRouter","Gemini","Groq","Cloudflare","Cohere","Mistral","OpenCode","Endpoint personalizado","ChatGPT (login oficial)"};
 static final String[] STT={"Android (reconhecimento do sistema)","OpenAI","Groq","Gemini Transcribe","Cloudflare","OpenRouter","Cohere","Mistral","OpenCode","Deepgram","Earlybird (em adaptação)","Parakeet / Nemotron (em adaptação)"};
 static String[] visionModels(int i){switch(i){
 case 1:return new String[]{"gpt-6-luna","gpt-4.1-mini","gpt-4o-mini"};
 case 2:return new String[]{"claude-haiku-5-5"};
 case 3:return new String[]{"anthropic/claude-haiku-5.5","google/gemini-2.5-flash"};
 case 4:return new String[]{"gemini-helium","gemini-3.1-flash-lite","gemini-2.5-flash"};
 case 5:return new String[]{"qwen/qwen3.8-27b"};
 case 6:return new String[]{"@cf/google/gemma-4-26b-a4b-it","@cf/qwen/qwen3.8-27b","@cf/meta/llama-4-scout-17b-16e-instruct","@cf/moondream/moondream3.1-9B-A2B"};
 case 7:return new String[]{"command-a-vision-07-2025","c4ai-aya-vision-32b"};
 case 8:return new String[]{"mistral-small-2603","ministral-14b-2512","ministral-8b-2512"};
 case 9:return new String[]{"","(informe ID e protocolo)"};
 case 10:return new String[]{"","(informe ID)"};
 case 11:return new String[]{""};
 default:return new String[]{""};}}
 static String[] sttModels(int i){switch(i){
 case 1:return new String[]{"gpt-4o-mini-transcribe","gpt-4o-transcribe","whisper-1"};
 case 2:return new String[]{"whisper-large-v3-turbo","whisper-large-v3"};
 case 3:return new String[]{"gemini-transcribe-1"};
 case 4:return new String[]{"@cf/openai/whisper-large-v3-turbo","@cf/openai/whisper","@cf/deepgram/nova-3"};
 case 5:return new String[]{"fish-audio/transcribe-2-pro:free","openai/whisper-large-v3-turbo","openai/whisper-large-v3","openai/gpt-4o-mini-transcribe","openai/gpt-transcribe","mistralai/voxtral-mini-transcribe-3-0","qwen/qwen-audio-3.1-asr-flash"};
 case 6:return new String[]{"cohere-transcribe-2.0","cohere-transcribe-2.0-nano"};
 case 7:return new String[]{"voxtral-mini-transcribe-3-0","voxtral-small-transcribe-3-0","voxtral-mini-transcribe-3-1"};
 case 8:return new String[]{""};
 case 9:return new String[]{"nova-3-pt-BR","nova-3-multi","flux-general-multi"};
 default:return new String[]{""};}}
 static boolean visionReady(int p){return p>=1&&p<=11;}
 static boolean sttReady(int p){return p>=0&&p<=9;}
}
