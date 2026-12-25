package online.xpsky.orbitadive;
import java.util.*;
/** Select the foreground application, never the keyboard, our floating overlay or a background app. */
final class WindowChoice {
 static final int APP=1,IME=2,SYSTEM=3,OVERLAY=4;
 static final class W{final int id,type;final boolean focused,active;W(int id,int type,boolean focused,boolean active){this.id=id;this.type=type;this.focused=focused;this.active=active;}}
 static int choose(List<W> list,int direct){
  // Do not look through an active system dialog or security surface.
  for(int i=0;i<list.size();i++){W w=list.get(i);if(w.type==SYSTEM&&(w.active||w.focused))return i;}
  for(int i=0;i<list.size();i++){W w=list.get(i);if(w.id==direct&&(w.type==APP||w.type==SYSTEM))return i;}
  int focus=-1,active=-1,sole=-1,fc=0,ac=0,count=0;
  for(int i=0;i<list.size();i++){W w=list.get(i);if(w.type!=APP)continue;count++;sole=i;if(w.focused){focus=i;fc++;}if(w.active){active=i;ac++;}}
  if(fc==1)return focus;if(fc>1)return -1;if(ac==1)return active;if(ac>1)return -1;return count==1?sole:-1;
 }
}
