package online.xpsky.orbitadive;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
/** Only the latest spoken turn is allowed to finish. Idle capture does not advance it. */
final class TurnGate {
 private final AtomicLong latest=new AtomicLong();
 private final ConcurrentHashMap<Long,Runnable> requests=new ConcurrentHashMap<>();
 private final Consumer<Runnable> cancelExecutor;
 TurnGate(Consumer<Runnable> cancelExecutor){this.cancelExecutor=cancelExecutor;}
 long get(){return latest.get();}
 long incrementAndGet(){long t=latest.incrementAndGet();for(java.util.Map.Entry<Long,Runnable> e:requests.entrySet())if(e.getKey()<t&&requests.remove(e.getKey(),e.getValue()))cancel(e.getValue());return t;}
 boolean current(long t){return latest.get()==t;}
 Runnable register(long t,Runnable hook){if(!current(t)){cancel(hook);return ()->{};}Runnable previous=requests.put(t,hook);if(previous!=null)cancel(previous);if(!current(t)&&requests.remove(t,hook))cancel(hook);return ()->requests.remove(t,hook);}
 private void cancel(Runnable hook){try{cancelExecutor.accept(hook);}catch(Exception ignored){}}
}
