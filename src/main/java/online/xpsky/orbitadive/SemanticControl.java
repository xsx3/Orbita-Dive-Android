package online.xpsky.orbitadive;
final class SemanticControl{
 static boolean address(String s){String q=ScreenCommand.key(s).replaceFirst("^(?:toque|toca|clique|clica|clicar|selecione|selecionar|abra|abre|abrir|va para|aperte|pressione|focalize|focar) +","").replaceFirst("^(?:na|no|em|a|o) +","");return q.matches("barra (?:de|do) (?:enderecos?|url|navegador)|barra de pesquisa do navegador|campo (?:de|do) (?:enderecos?|url)|enderecos?|url|omnibox|address bar|location bar|barra de enderecos do navegador");}
 static boolean browser(String p){return p!=null&&(p.matches("(?i)(?:com\\.android\\.chrome(?:\\..*)?|com\\.chrome\\.(?:beta|dev|canary)|com\\.brave\\.browser(?:\\..*)?|org\\.mozilla\\.(?:firefox|fenix|focus)(?:\\..*)?|com\\.opera\\.browser(?:\\..*)?|com\\.microsoft\\.emmx(?:\\..*)?|com\\.mi\\.globalbrowser|com\\.android\\.browser|com\\.sec\\.android\\.app\\.sbrowser|com\\.duckduckgo\\.mobile\\.android|com\\.vivaldi\\.browser)"));}
 static int addressScore(String pkg,String label,String metadata,boolean editable,boolean edge){String title=ScreenCommand.key(label),m=ScreenCommand.key(metadata),all=title+" "+m;
  if(ControlsCommand.blocked(m))return 0;
  if(all.matches(".*(?:barra de enderecos?|address bar|location bar|omnibox|pesquisar ou digitar (?:a |um )?(?:url|enderecos?)|search or (?:type|enter) (?:a |web )?(?:url|address)|digitar endereco (?:web|ou pesquisar)).*"))return 125;
  if(browser(pkg)&&m.matches(".*(?:url_bar|urlbar|address_bar|addressbar|location_bar|locationbar|omnibox|url_input|url_edit_text|mozac_browser_toolbar_url_view|mozac_browser_toolbar_edit_url_view).*"))return 130;
  if(browser(pkg)&&edge&&(editable||m.contains("toolbar"))&&(title.matches("https?://.*|www\\..*")||m.matches(".*(?:toolbar_url|toolbar_address|url_input|search_or_type|search_or_enter).*")))return 105;
  return 0;
 }
 static String alias(String s){String q=ScreenCommand.label(s);if(q.matches("tres pontinhos|tres pontos|menu de opcoes|mais opcoes|menu"))return "menu";if(q.matches("lupa|pesquisa|pesquisar|busca|buscar|barra de pesquisa|campo de pesquisa"))return "search";if(q.matches("aba|abas|guia|guias|alternador de abas"))return "tabs";return "";}
 static int aliasScore(String kind,String label){String q=ScreenCommand.key(label);if(kind.equals("menu")&&q.matches("menu|mais opcoes|more options|more|menu de opcoes|menu principal"))return 105;if(kind.equals("search"))return ScreenCommand.searchScore(q);if(kind.equals("tabs")&&q.matches("abas|guias|tabs|mostrar abas|alternar abas|alternador de abas|tab switcher|open tabs|switch tabs"))return 110;return 0;}
}
