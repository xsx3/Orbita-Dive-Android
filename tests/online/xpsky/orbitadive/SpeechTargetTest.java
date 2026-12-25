package online.xpsky.orbitadive;
final class SpeechTargetTest{
 public static void main(String[] a){int n=0;
 for(String s:new String[]{"Muse da Meta","Muse da Meta, 4,8 estrelas","Muse da Meta • Meta Platforms","Muzi da Meta"}){if(SpeechTarget.score("Muzi da Meta",s)<100)throw new AssertionError(s);n++;}
 for(String s:new String[]{"Muse Lite","Muse da Meta Pro","Meta AI","4,8 estrelas","Instalar","Anúncios do Facebook"}){if(SpeechTarget.score("Muzi da Meta",s)!=0)throw new AssertionError(s);n++;}
 if(SpeechTarget.score("Facebook","Facebook Lite")!=0||SpeechTarget.score("Facebook","Anúncios do Facebook")!=0||SpeechTarget.score("Facebook","4,5 estrelas")!=0)throw new AssertionError("distinct names");n+=3;
 for(String s:new String[]{"Muse da Meta","Muzi da Meta","Barra de endereço","Facebook","Instagram"}){if(!SpeechTarget.bareCandidate(s))throw new AssertionError(s);n++;}
 for(String s:new String[]{"eu não sei","boa noite","na verdade","então tá","Instalar aplicativo","apagar arquivos","obrigado"}){if(SpeechTarget.bareCandidate(s))throw new AssertionError(s);n++;}
 System.out.println("OK "+n+" visible spoken-name checks");
 }
}
