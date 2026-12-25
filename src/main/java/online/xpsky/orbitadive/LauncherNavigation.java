package online.xpsky.orbitadive;
import java.util.*;
final class LauncherNavigation{
 static boolean drawer(String s){String q=ScreenCommand.key(s).replaceFirst("^(?:abra|abre|abrir|mostre|mostra|mostrar|exiba|exibir|puxe|puxa|puxar|va para|ir para|acesse|acessar) +","").replaceFirst("^(?:a |o |os |as )","");return q.matches("gaveta(?: de| dos| das)? (?:apps|aplicativos|aplicacoes)|gaveta|todos (?:os )?(?:apps|aplicativos)|lista (?:de|dos) (?:apps|aplicativos)|app drawer");}
 static boolean drawerMarker(String s){String q=ScreenCommand.key(s);return q.matches("pesquisar por apps|pesquisar apps|pesquisar aplicativos|buscar aplicativos|buscar apps|search apps|search applications|todos os aplicativos|all apps");}
 static boolean tabs(String a,String b){return ScreenCommand.key(a).matches("pessoal|personal")&&ScreenCommand.key(b).matches("trabalho|work");}
 static boolean drawerButton(String s){return ScreenCommand.key(s).matches("todos os apps|todos os aplicativos|all apps|gaveta de apps|gaveta de aplicativos|app drawer");}
 static boolean chooserTitle(String s){return ScreenCommand.key(s).matches("selecionar app|selecionar aplicativo|selecione o app|selecione o aplicativo|escolher app|escolher aplicativo|escolha o app|escolha o aplicativo|select app|select application|choose app|choose application");}
 static boolean cancel(String s){return ScreenCommand.key(s).matches("cancelar|cancel");}
 static String appLabel(String s){return ScreenCommand.key(TargetMatch.title(s)).replaceFirst(" +(?:\\((?:app duplo|app clonado|clonado|clone|dual app)\\)|(?:app duplo|app clonado|clonado|clone|dual app))$","").trim();}
 static boolean sameChoices(String a,String b){String x=appLabel(a),y=appLabel(b);return !x.isEmpty()&&x.equals(y)&&!chooserTitle(x)&&!cancel(x)&&!ControlsCommand.blocked(x)&&!TargetMatch.metadataOnly(x);}
 static int choice(String s,String expected){int n=SelectionCommand.ordinal(s);if(n>0)return n<=2?n:0;String q=ScreenCommand.key(s).replaceFirst("^(?:toque|clique|escolha|escolher|selecione|selecionar|aperte|abra|abre|abrir) +","").replaceFirst("^(?:no|na|em|o|a) +","");String name=appLabel(expected==null?"":expected);
  if(!name.isEmpty()&&q.startsWith(name+" "))q=q.substring(name.length()).trim();q=q.replaceFirst("^(?:opcao|numero) +","");int number=ControlsCommand.cardinal(q);return number>=1&&number<=2?number:0;}
 static boolean trustedResolverPackage(String p){return p.equals("android")||p.equals("com.android.intentresolver")||p.equals("com.google.android.intentresolver")||p.equals("com.miui.home")||p.equals("com.mi.android.globallauncher")||p.equals("com.miui.securitycenter")||p.equals("com.miui.securityadd")||p.equals("com.miui.securitycore")||p.equals("com.miui.xspace");}
}
