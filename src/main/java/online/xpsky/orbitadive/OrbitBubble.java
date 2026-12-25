package online.xpsky.orbitadive;
import android.content.Context;
import android.graphics.*;
import android.view.View;
/** A fixed, self-drawn icon, independent of Button/HyperOS theme and font scaling. */
final class OrbitBubble extends View {
 private final Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);
 private int mode=0;
 OrbitBubble(Context c){super(c);setClickable(true);setLongClickable(true);setFocusable(true);setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_YES);}
 void mode(int value){if(mode!=value){mode=value;invalidate();}}
 @Override protected void onDraw(Canvas c){super.onDraw(c);float w=getWidth(),h=getHeight(),r=Math.min(w,h)*.43f,cx=w/2,cy=h/2;
  p.setStyle(Paint.Style.FILL);p.setColor(mode==0?0xff40364f:mode==3?0xffa06a22:mode==2?0xff4d3387:0xff7846ce);c.drawCircle(cx,cy,r,p);
  p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(Math.max(1,r*.07f));p.setColor(0xffc8aaff);c.drawCircle(cx,cy,r*.98f,p);
  p.setStyle(Paint.Style.FILL);p.setColor(0xfff9f4ff);
  if(mode==0){c.drawRoundRect(cx-r*.27f,cy-r*.38f,cx-r*.09f,cy+r*.38f,r*.05f,r*.05f,p);c.drawRoundRect(cx+r*.09f,cy-r*.38f,cx+r*.27f,cy+r*.38f,r*.05f,r*.05f,p);}
  else if(mode==2){for(int i=-1;i<=1;i++)c.drawCircle(cx+i*r*.27f,cy,r*.095f,p);}
  else if(mode==3){c.drawRoundRect(cx-r*.07f,cy-r*.43f,cx+r*.07f,cy+r*.17f,r*.05f,r*.05f,p);c.drawCircle(cx,cy+r*.43f,r*.085f,p);}
  else {c.drawRoundRect(cx-r*.16f,cy-r*.48f,cx+r*.16f,cy+r*.1f,r*.16f,r*.16f,p);p.setStyle(Paint.Style.STROKE);p.setStrokeCap(Paint.Cap.ROUND);p.setStrokeWidth(r*.09f);c.drawArc(cx-r*.32f,cy-r*.34f,cx+r*.32f,cy+r*.29f,0,180,false,p);c.drawLine(cx,cy+r*.29f,cx,cy+r*.48f,p);c.drawLine(cx-r*.15f,cy+r*.48f,cx+r*.15f,cy+r*.48f,p);p.setStyle(Paint.Style.FILL);}
 }
}
