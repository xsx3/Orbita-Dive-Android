package online.xpsky.orbitadive;
final class ContinuousListenTest {
 public static void main(String[] args){
 String[] busy={"Ouvindo...","Transcrevendo...","Procurando o alvo...","Pausado.","Transcrição: API retornou HTTP 429","Motor de voz ainda não disponível."};
 for(String s:busy)if(ContinuousListen.shouldRearm(s))throw new AssertionError("Unexpected restart: "+s);
 for(String s:new String[]{"Pronto.","Abrindo YouTube","Toque realizado: Buscar","Confirme: Buscar","Diga toque no número desejado.","Cancelado.","Texto inserido.","Visão: falha."})if(!ContinuousListen.shouldRearm(s))throw new AssertionError("No restart: "+s);
 VoiceEndpoint e=new VoiceEndpoint(700,true,ContinuousListen.IDLE_MS);short[] silent=new short[320];
 for(int i=0;i<1499;i++)if(e.accept(silent,320)!=VoiceEndpoint.Decision.WAIT)throw new AssertionError("Idle premature");
 if(e.accept(silent,320)!=VoiceEndpoint.Decision.EMPTY||e.hasSpeech()||e.clip(new byte[960000]).length!=0)throw new AssertionError("Idle audio transmitted");
 if(CapsuleState.ICON_DP+2*CapsuleState.PADDING_DP>52||CapsuleState.LABEL_MAX_DP!=0)throw new AssertionError("Oversized floating button");
 System.out.println("OK 17 continuous listening checks (busy, rearm, idle no-upload, icon)");
 }
}
