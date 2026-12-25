package online.xpsky.orbitadive;
import okhttp3.*;import okio.ByteString;import org.json.*;import java.io.IOException;import java.util.concurrent.*;import java.util.function.BooleanSupplier;
final class Flux {
 static final String ENDPOINT="wss://api.deepgram.com/v2/listen?model=flux-general-multi&encoding=linear16&sample_rate=16000&language_hint=pt&eot_threshold=1.0&eot_timeout_ms=30000";
 static String complete(byte[] pcm,String key,BooleanSupplier valid)throws Exception{
  if(key.isEmpty())throw new IllegalArgumentException("Configure a chave de transcrição.");if(pcm.length<6400||pcm.length>480000)throw new IOException("Áudio inválido.");
  OkHttpClient c=new OkHttpClient.Builder().followRedirects(false).followSslRedirects(false).connectTimeout(10,TimeUnit.SECONDS).readTimeout(0,TimeUnit.SECONDS).build();
  CompletableFuture<String> result=new CompletableFuture<>();Request req=new Request.Builder().url(ENDPOINT).header("Authorization","Token "+key).build();
  WebSocket socket=c.newWebSocket(req,new WebSocketListener(){
   public void onOpen(WebSocket w,Response response){if(!valid.getAsBoolean()){w.cancel();return;}for(int off=0;off<pcm.length;off+=2560){if(!valid.getAsBoolean()||!w.send(ByteString.of(pcm,off,Math.min(2560,pcm.length-off)))){w.cancel();return;}}w.send("{\"type\":\"ForceEndTurn\"}");}
   public void onMessage(WebSocket w,String msg){try{if(msg.length()>524288)throw new JSONException("Resposta longa");JSONObject o=new JSONObject(msg);if("Error".equals(o.optString("type")))throw new JSONException("Deepgram recusou");if("TurnInfo".equals(o.optString("type"))&&"EndOfTurn".equals(o.optString("event"))){result.complete(o.optString("transcript","").trim());w.close(1000,"");}}catch(Exception e){result.completeExceptionally(e);w.cancel();}}
   public void onFailure(WebSocket w,Throwable e,Response r){result.completeExceptionally(new IOException(r==null?"Conexão Flux interrompida":"API retornou HTTP "+r.code()));}
   public void onClosed(WebSocket w,int code,String reason){if(!result.isDone())result.completeExceptionally(new IOException("Flux encerrou sem transcrição"));}
  });
  try{long end=System.nanoTime()+TimeUnit.SECONDS.toNanos(20);while(valid.getAsBoolean()&&System.nanoTime()<end){try{return result.get(250,TimeUnit.MILLISECONDS);}catch(TimeoutException ignored){}}throw new IOException("Flux interrompido");}finally{socket.cancel();c.dispatcher().executorService().shutdown();c.connectionPool().evictAll();}
 }
}
