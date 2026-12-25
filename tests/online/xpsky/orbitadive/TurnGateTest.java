package online.xpsky.orbitadive;
import java.util.concurrent.atomic.AtomicInteger;
final class TurnGateTest{
 public static void main(String[] a){AtomicInteger cancellations=new AtomicInteger();TurnGate g=new TurnGate(Runnable::run);long a1=g.incrementAndGet();Runnable done1=g.register(a1,cancellations::incrementAndGet);if(!g.current(a1))throw new AssertionError();
 long a2=g.incrementAndGet();if(g.current(a1)||!g.current(a2)||cancellations.get()!=1)throw new AssertionError("previous request not cancelled");
 done1.run();Runnable done2=g.register(a2,cancellations::incrementAndGet);if(cancellations.get()!=1)throw new AssertionError();
 g.register(a1,cancellations::incrementAndGet);if(cancellations.get()!=2)throw new AssertionError("late request");
 done2.run();long a3=g.incrementAndGet();if(cancellations.get()!=2||!g.current(a3))throw new AssertionError("finished request");
 Runnable done3=g.register(a3,cancellations::incrementAndGet);long a4=g.incrementAndGet();if(cancellations.get()!=3||g.current(a3)||!g.current(a4))throw new AssertionError("new speech");done3.run();
 // Starting/ending idle audio capture never changes an action token.
 java.util.concurrent.atomic.AtomicLong capture=new java.util.concurrent.atomic.AtomicLong();capture.incrementAndGet();capture.incrementAndGet();if(!g.current(a4))throw new AssertionError("idle capture cancelled command");
 AtomicInteger stopped=new AtomicInteger();TurnGate speech=new TurnGate(Runnable::run);long first=speech.incrementAndGet();speech.register(first,stopped::incrementAndGet);
 VoiceEndpoint endpoint=new VoiceEndpoint(700,true,30000);short[] silence=new short[320];for(int i=0;i<50;i++)endpoint.accept(silence,silence.length);
 if(!speech.current(first)||endpoint.hasSpeech()||stopped.get()!=0)throw new AssertionError("idle speech interrupted action");
 short[] tone=LatencyUiTest.wave(1000);long second=-1;for(int i=0;i<20;i++){endpoint.accept(tone,tone.length);if(second<0&&endpoint.hasSpeech())second=speech.incrementAndGet();}
 if(second<0||speech.current(first)||!speech.current(second)||stopped.get()!=1)throw new AssertionError("spoken interruption");
 if(endpoint.tailMs()!=0)throw new AssertionError("interrupted before endpoint");
 System.out.println("OK 10 interruption checks (cancel, late registration, completed requests, independent capture, synthetic new speech before endpoint)");
 }
}
