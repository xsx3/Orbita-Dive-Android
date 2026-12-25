package online.xpsky.orbitadive;
import java.util.Arrays;
final class TargetMatchTest{
 public static void main(String[] a){int n=0;
 String[] same={"Facebook 4,7 ★","Facebook, 4,7 estrelas","Facebook","Facebook, 4,5 estrelas","Facebook • 4,5 estrelas","Facebook 4,5 estrelas","Facebook, Meta Platforms, Inc., 4,5 estrelas","4,5 estrelas, Facebook","Facebook\n4,5 estrelas"};
 for(String s:same){if(TargetMatch.score("Facebook",s)<112)throw new AssertionError(s+" => "+TargetMatch.title(s));n++;}
 for(String s:new String[]{"Anúncios do Facebook, 4,5 estrelas","Anúncios do Facebook","Facebook Lite","Facebook Lite, 4,5 estrelas","4,5 estrelas","Meta Platforms, Inc.","Messenger","Facebook Pro","Facebook Ads, 4,5 estrelas","Aplicativo Facebook Lite","4,5"}){if(TargetMatch.score("Facebook",s)!=0)throw new AssertionError(s);n++;}
 for(String s:new String[]{"4,5 estrelas","4.5 stars","4,5","Nota 4,5 estrelas","10 mi+","95 MB","Grátis"}){if(!TargetMatch.metadataOnly(s))throw new AssertionError(s);n++;}
 if(!TargetMatch.compatibleParent("Facebook","4,5 estrelas")||!TargetMatch.compatibleParent("Facebook","Facebook, 4,5 estrelas")||TargetMatch.compatibleParent("Facebook","Facebook Lite")||TargetMatch.compatibleParent("4,5 estrelas","Facebook"))throw new AssertionError("mapping");n+=4;
 if(TargetMatch.score("Facebook",Arrays.asList("4,5 estrelas","Facebook"))!=120)throw new AssertionError("alias");n++;
 if(!TargetMatch.conflictingTitle("Facebook","Anúncios do Facebook, 4,5 estrelas")||!TargetMatch.conflictingTitle("Facebook","Facebook Lite")||TargetMatch.conflictingTitle("Facebook","Facebook, 4,7 estrelas")||TargetMatch.conflictingTitle("Facebook","4,5 estrelas"))throw new AssertionError("distinct card");n+=4;
 System.out.println("OK "+n+" card title and metadata checks");
 }
}
