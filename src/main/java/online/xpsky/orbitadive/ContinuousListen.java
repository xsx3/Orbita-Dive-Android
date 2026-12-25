package online.xpsky.orbitadive;
/** One recording/command at a time, then resume until the user pauses. */
final class ContinuousListen {
 static final int IDLE_MS=30000,CAPTURE_MS=45000;
 static boolean shouldRearm(String status){return !status.startsWith("Ouvindo")&&!status.startsWith("Transcrevendo")&&!status.startsWith("Procurando")&&!status.startsWith("Executando")&&!status.startsWith("Pausado")&&!pauseOnError(status);}
 static boolean pauseOnError(String s){return s.startsWith("Transcrição:")||s.startsWith("Motor de voz")||s.startsWith("Reconhecimento Android: erro")||s.startsWith("Reconhecimento Android falhou")||s.startsWith("Reconhecimento Android indisponível");}
}
