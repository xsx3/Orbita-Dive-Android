package online.xpsky.orbitadive;
final class OverlayPosition{
 static int clamp(int v,int max){return Math.max(0,Math.min(Math.max(0,max),v));}
 static int fromFraction(int f,int available){return clamp((int)Math.round(clamp(f,10000)*Math.max(0,available)/10000d),available);}
 static int fraction(int pos,int available){return available<=0?0:clamp((int)Math.round(10000d*clamp(pos,available)/available),10000);}
}
