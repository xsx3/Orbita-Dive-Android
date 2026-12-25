package online.xpsky.orbitadive;
import java.util.Arrays;
final class TranscriptCaptionTest{
 public static void main(String[] a){
 if(!TranscriptCaption.text("  Abre  Spotify  ",false).equals("Abre Spotify"))throw new AssertionError();
 if(!TranscriptCaption.text("Rolar para baixo",false).equals("Rolar para baixo"))throw new AssertionError();
 if(!TranscriptCaption.text("minha senha é 123",false).equals("Fala recebida"))throw new AssertionError();
 if(!TranscriptCaption.text("teste",true).equals("Fala recebida"))throw new AssertionError();
 if(!TranscriptCaption.text("   ",false).isEmpty())throw new AssertionError();
 StringBuilder longText=new StringBuilder();for(int i=0;i<180;i++)longText.append("a");if(TranscriptCaption.text(longText.toString(),false).length()>150)throw new AssertionError();
 if(!Arrays.equals(TranscriptCaption.place(300,100,52,160,30,360,680,5,8),new int[]{135,111}))throw new AssertionError("left");
 if(!Arrays.equals(TranscriptCaption.place(5,100,52,160,30,360,680,5,8),new int[]{62,111}))throw new AssertionError("right");
 int[] p=TranscriptCaption.place(140,670,52,200,60,360,680,5,8);if(p[0]<0||p[0]+200>360||p[1]<8||p[1]+60>680)throw new AssertionError("clamp");
 if(TranscriptCaption.TTL_MS!=3500)throw new AssertionError();
 System.out.println("OK 10 temporary transcript checks (text, masking, bounds, timeout)");
 }
}
