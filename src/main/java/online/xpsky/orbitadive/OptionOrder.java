package online.xpsky.orbitadive;
import java.util.*;
/** Orders actual visible option rows, excluding navigation and metadata. */
final class OptionOrder{
 static final class C{final int id,priority,row,col,x,y,w,h;final String group,label;C(int id,String group,int priority,int row,int col,int x,int y,int w,int h,String label){this.id=id;this.group=group;this.priority=priority;this.row=row;this.col=col;this.x=x;this.y=y;this.w=w;this.h=h;this.label=label;}long area(){return (long)w*h;}}
 static int choose(List<C> input,int ordinal){if(ordinal<1)return -1;Map<String,List<C>> groups=new LinkedHashMap<>();for(C c:input)if(c.priority>0&&c.w>0&&c.h>0&&!SelectionCommand.excluded(c.label))groups.computeIfAbsent(c.group,k->new ArrayList<>()).add(c);
  int best=0,winner=-1;boolean ambiguous=false;for(List<C> raw:groups.values()){
   ArrayList<C> items=new ArrayList<>();for(C c:raw){int duplicate=-1;for(int i=0;i<items.size();i++){C e=items.get(i);boolean sameRow=c.row>=0&&c.col>=0&&c.row==e.row&&c.col==e.col;boolean sameBounds=c.x==e.x&&c.y==e.y&&c.w==e.w&&c.h==e.h;boolean nested=(c.x>=e.x&&c.y>=e.y&&c.x+c.w<=e.x+e.w&&c.y+c.h<=e.y+e.h)||(e.x>=c.x&&e.y>=c.y&&e.x+e.w<=c.x+c.w&&e.y+e.h<=c.y+c.h);if(sameRow||sameBounds||nested){duplicate=i;break;}}if(duplicate<0)items.add(c);else if(c.area()>items.get(duplicate).area())items.set(duplicate,c);}
   if(items.size()<ordinal)continue;boolean indexed=true;for(C c:items)if(c.row<0||c.col<0)indexed=false;if(indexed)items.sort(Comparator.comparingInt((C c)->c.row).thenComparingInt(c->c.col).thenComparingInt(c->c.y).thenComparingInt(c->c.x));else{items.sort(Comparator.comparingInt((C c)->c.y).thenComparingInt(c->c.x));for(int begin=0;begin<items.size();){int end=begin+1;C first=items.get(begin);while(end<items.size()&&items.get(end).y-first.y<=Math.max(4,Math.min(first.h,items.get(end).h)/4))end++;items.subList(begin,end).sort(Comparator.comparingInt((C c)->c.x).thenComparingInt(c->c.y));begin=end;}}int rank=0;for(C c:items)rank=Math.max(rank,c.priority);if(rank>best){best=rank;winner=items.get(ordinal-1).id;ambiguous=false;}else if(rank==best&&winner!=items.get(ordinal-1).id)ambiguous=true;
  }return ambiguous?-1:winner;
 }
}
