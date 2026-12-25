package online.xpsky.orbitadive;
final class SpeechIntent {
 static String command(String raw){return ScreenCommand.key(raw).replaceFirst("^orbita[,;: ]+","").replaceFirst("^(por favor[, ]+|pode |eu quero que voce )","").trim();}
 static boolean recognized(String raw){String q=command(raw);return VisionSummary.requested(q)||q.matches("confirmar alvo|confirmar|cancelar|parar|pare|inicio|tela inicial|ir para inicio|voltar|volte|recentes|apps recentes")||q.matches("^(abra|abre|abrir|toque|toca|clicar|clique|clica|selecione|selecionar|pressione|aperte|aperta|digite|digitar|escreva|rolar|role|rola|deslize|deslizar) .+")||SelectionCommand.clearText(q)||SelectionCommand.ordinal(q)>0||ControlsCommand.showNumbers(q)||ControlsCommand.submit(q)||ControlsCommand.number(q,false)>0||ScreenCommand.search(q)||ScreenCommand.commonTarget(q)||LauncherNavigation.drawer(q)||SemanticControl.address(q)||!SemanticControl.alias(q).isEmpty()||q.matches("whatsapp [12]|whatsapp (?:um|dois)|opcao [12]|[12]|um|dois");}
 static boolean fatal(String s){String q=s.toLowerCase(java.util.Locale.ROOT);return q.contains("configure a chave")||q.contains("http 401")||q.contains("http 403")||q.contains("http 402");}
}
