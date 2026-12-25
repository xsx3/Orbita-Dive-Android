package online.xpsky.orbitadive;
import java.util.*;
final class TargetMatch{
 static String key(String s){return ScreenCommand.key(s);}
 static boolean metadataOnly(String s){String q=key(s);return q.matches("(?:nota |avaliacao |rating |classificacao )?\\d+(?:[,.]\\d+)?(?:\\s*(?:de 5|/ ?5|out of 5))?(?:\\s*(?:estrelas?|stars?|★))?")||q.matches("\\d+(?:[,.]\\d+)?\\s*(?:mil|mi|m|bi|k|gb|mb|kb|downloads?|instalacoes|avaliacoes|reviews?)\\+?")||q.matches("gratis|gratuito|free|anuncio|patrocinado|ad|sponsored");}
 static String title(String source){if(source==null)return "";String s=source.trim();if(s.isEmpty()||metadataOnly(s))return s;
  // Preserve full app names (including Lite/Pro); strip only obvious card metadata.
  String[] parts=s.split("(?:\\r?\\n|\\s+[•·|]\\s+|,(?!\\d)\\s*)");
  if(parts.length>1){for(String part:parts){String t=part.trim();if(!t.isEmpty()&&!metadataOnly(t))return title(t);}}
  String t=s.replaceFirst("(?i)\\s*[-–—.:]?\\s+(?:(?:nota|avaliação|avaliacao|rating)\\s+)?\\d[,.]\\d+\\s*(?:estrelas?|stars?|★)(?:\\b|$).*$","").trim();
  return t.isEmpty()?s:t;
 }
 static int score(String wanted,String raw){String w=key(wanted),r=key(raw);if(w.isEmpty()||r.isEmpty())return 0;if(w.equals(r))return 120;if(metadataOnly(raw))return 0;String t=key(title(raw));if(w.equals(t)&&!metadataOnly(t))return 112;return 0;}
 static int score(String wanted,Collection<String> aliases){int best=0;for(String a:aliases)best=Math.max(best,score(wanted,a));return best;}
 static boolean conflictingTitle(String wanted,String raw){String w=key(wanted),t=key(title(raw));if(w.isEmpty()||t.isEmpty()||w.equals(t)||metadataOnly(t))return false;return (" "+t+" ").contains(" "+w+" ");}
 static boolean compatibleParent(String child,String parent){if(child==null||child.trim().isEmpty()||metadataOnly(child))return false;return parent==null||parent.trim().isEmpty()||metadataOnly(parent)||score(child,parent)>0||(ScreenCommand.searchScore(child)>0&&ScreenCommand.searchScore(parent)>0);}
}
