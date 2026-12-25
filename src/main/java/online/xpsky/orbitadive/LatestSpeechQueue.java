package online.xpsky.orbitadive;
final class LatestSpeechQueue<T>{
 private final int limit;private int running;private T pending;
 LatestSpeechQueue(int limit){this.limit=limit;}
 boolean offer(T next){if(running<limit){running++;return true;}pending=next;return false;}
 T finished(){if(running<=0)return null;if(pending!=null){T next=pending;pending=null;return next;}running--;return null;}
 void clearPending(){pending=null;}void reset(){pending=null;running=0;}int running(){return running;}
}
