package online.xpsky.orbitadive;
import android.app.*;
import android.os.*;
import android.content.*;
import android.content.pm.ServiceInfo;
public final class LoginService extends Service{
 static volatile PlanAuth.Attempt attempt;
 static volatile String message="";
 static volatile boolean running=false;
 static synchronized PlanAuth.Attempt prepare(Prefs p,String previous)throws Exception{if(attempt!=null)attempt.close();attempt=new PlanAuth.Attempt(p,previous);message="Aguardando autorização no navegador";return attempt;}
 static synchronized void cancel(){if(attempt!=null)attempt.close();attempt=null;running=false;message="Autorização interrompida.";}
 @Override public IBinder onBind(Intent i){return null;}
 @Override public int onStartCommand(Intent i,int flags,int startId){if(i!=null&&"cancel".equals(i.getAction())){cancel();stopSelf();return START_NOT_STICKY;}PlanAuth.Attempt a=attempt;if(a==null){stopSelf();return START_NOT_STICKY;}NotificationManager n=getSystemService(NotificationManager.class);n.createNotificationChannel(new NotificationChannel("dive_login","Autorização ChatGPT",NotificationManager.IMPORTANCE_LOW));Notification note=new Notification.Builder(this,"dive_login").setSmallIcon(android.R.drawable.ic_lock_lock).setContentTitle("Conectando ao ChatGPT").setContentText("Conclua o login no seu navegador.").setOngoing(true).addAction(new Notification.Action.Builder(null,"Cancelar",PendingIntent.getService(this,70,new Intent(this,LoginService.class).setAction("cancel"),PendingIntent.FLAG_IMMUTABLE)).build()).setContentIntent(PendingIntent.getActivity(this,71,new Intent(this,MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP),PendingIntent.FLAG_IMMUTABLE)).build();
 try{if(Build.VERSION.SDK_INT>=34)startForeground(75,note,ServiceInfo.FOREGROUND_SERVICE_TYPE_SHORT_SERVICE);else startForeground(75,note);}catch(Exception e){cancel();stopSelf();return START_NOT_STICKY;}running=true;
 new Thread(()->{try{a.run(new Prefs(this));if(attempt==a)message="Conta ChatGPT conectada!";}catch(Exception e){if(attempt==a){String t=e.getMessage();message=t!=null&&(t.startsWith("API retornou")||t.startsWith("Autorização")||t.startsWith("Tempo esgotado")||t.startsWith("Uso do plano")||t.startsWith("Identidade"))?t:"Não foi possível concluir a autorização. Tente novamente.";}}finally{if(attempt==a){attempt=null;running=false;stopSelf(startId);}}},"orbita-oauth").start();return START_NOT_STICKY;}
 @Override public void onDestroy(){if(attempt!=null)cancel();super.onDestroy();}
}
