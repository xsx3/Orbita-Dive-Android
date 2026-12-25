package online.xpsky.orbitadive;
import android.app.*;
import android.content.*;
import android.os.*;
import android.content.pm.ServiceInfo;
public final class MicService extends Service{
 static volatile boolean active;static volatile String failure="",state="Inativo";static MicService service;
 public IBinder onBind(Intent i){return null;}
 Notification note(String state,String detail){
  PendingIntent stop=PendingIntent.getService(this,1,new Intent(this,MicService.class).setAction("stop"),PendingIntent.FLAG_IMMUTABLE|PendingIntent.FLAG_UPDATE_CURRENT);
  return new Notification.Builder(this,"dive_session").setSmallIcon(android.R.drawable.ic_btn_speak_now).setContentTitle("Órbita Dive 0.0.16 · "+state).setContentText(detail.isEmpty()?"Escuta contínua. Botão flutuante para pausar.":detail).setOngoing(true).setOnlyAlertOnce(true).addAction(new Notification.Action.Builder(null,"Encerrar",stop).build()).setContentIntent(PendingIntent.getActivity(this,0,new Intent(this,MainActivity.class),PendingIntent.FLAG_IMMUTABLE)).build();
 }
 static void report(String next,String detail){state=next;MicService s=service;if(s!=null&&active)try{s.getSystemService(NotificationManager.class).notify(44,s.note(next,detail));}catch(Exception ignored){}}
 @Override public int onStartCommand(Intent i,int f,int id){
  if(i!=null&&"stop".equals(i.getAction())){stopSelf();return START_NOT_STICKY;}
  if(active)return START_NOT_STICKY;
  failure="";service=this;state="Iniciando";
  if(DiveService.instance==null){failure="Acessibilidade não conectada.";stopSelf();return START_NOT_STICKY;}
  NotificationManager n=getSystemService(NotificationManager.class);n.createNotificationChannel(new NotificationChannel("dive_session","Órbita Dive • sessão de voz",NotificationManager.IMPORTANCE_LOW));
  try{startForeground(44,note(state,""),ServiceInfo.FOREGROUND_SERVICE_TYPE_MICROPHONE);active=true;DiveService.instance.startSession();}catch(Exception e){failure="Android não iniciou o microfone ("+e.getClass().getSimpleName()+").";stopSelf();}return START_NOT_STICKY;
 }
 @Override public void onDestroy(){active=false;service=null;state="Inativo";if(DiveService.instance!=null)DiveService.instance.stopSession();super.onDestroy();}
}
