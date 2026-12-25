package online.xpsky.orbitadive;
import java.util.*;
/** Compare complete spoken names, not substrings or isolated ratings. */
final class SpeechTarget{
 static String phonetic(String token){String s=ScreenCommand.key(token).replace("ph","f").replace("qu","k").replace("ck","k").replace('y','i').replaceAll("(?<=[aeiou])s(?=[aeiou])","z").replaceAll("e$","i").replaceAll("o$","u").replaceAll("(.)\\1+","$1");return s;}
 static String[] terms(String text){return Arrays.stream(ScreenCommand.key(text).split("\\s+")).filter(s->!s.matches("a|o|as|os|de|da|do|das|dos")).toArray(String[]::new);}
 static int distance(String a,String b){int[] prev=new int[b.length()+1];for(int j=0;j<prev.length;j++)prev[j]=j;for(int i=1;i<=a.length();i++){int[] row=new int[b.length()+1];row[0]=i;for(int j=1;j<=b.length();j++)row[j]=Math.min(Math.min(row[j-1]+1,prev[j]+1),prev[j-1]+(a.charAt(i-1)==b.charAt(j-1)?0:1));prev=row;}return prev[b.length()];}
 static int score(String wanted,String candidate){int exact=TargetMatch.score(wanted,candidate);if(exact>0)return exact;if(TargetMatch.metadataOnly(candidate)||TargetMatch.conflictingTitle(wanted,candidate))return 0;String[] w=terms(wanted),c=terms(TargetMatch.title(candidate));if(w.length==0||w.length!=c.length||w.length>5)return 0;int differences=0,total=0,changed=0;boolean meaningful=false;
  for(int i=0;i<w.length;i++){String a=phonetic(w[i]),b=phonetic(c[i]);if(a.length()>=4&&b.length()>=4)meaningful=true;int d=distance(a,b);if(d>0){changed++;if(Math.min(a.length(),b.length())<4||d>Math.max(1,Math.max(a.length(),b.length())/4))return 0;}differences+=d;total+=Math.max(a.length(),b.length());}
  if(!meaningful)return 0;if(differences==0)return 108;if(changed<=1&&differences*5<=total)return 90;return 0;}
 static boolean bareCandidate(String raw){String q=SpeechIntent.command(raw);return ScreenCommand.bare(q)&&!ControlsCommand.blocked(q)&&!q.matches("^(?:eu|voce|ele|ela|eles|elas|nos|a gente|mas|porque|por que|entao|na verdade|nao sei|nao quero|nao consegui|que legal|muito bom|tudo bem|ta certo|ta bom|como vai|so um|pera ai|obrigado|obrigada|ola|oi|bom dia|boa tarde|boa noite|ah|hum|uhum|risos)(?: |$).*");}
}
