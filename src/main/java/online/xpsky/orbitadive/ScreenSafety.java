package online.xpsky.orbitadive;
import java.util.Locale;
final class ScreenSafety {
 /** No installed-application denylist: names never prevent launching an app. */
 static boolean launchAllowed(String pkg){return pkg!=null&&!pkg.trim().isEmpty();}
 /** System authorization windows are not ordinary app UI; do not grant permissions or defeat authentication. */
 static boolean authorizationSurface(String pkg){
  String q=pkg.toLowerCase(Locale.ROOT);
  return q.equals("com.android.permissioncontroller")||q.equals("com.google.android.permissioncontroller")||q.equals("com.android.packageinstaller")||q.equals("com.google.android.packageinstaller");
 }
 /** Private screens still support local accessibility commands, without uploading their contents. */
 static boolean localOnly(String pkg,boolean credential){
  String q=pkg.toLowerCase(Locale.ROOT);
  return credential||q.equals("online.xpsky.orbitadive")||q.contains("bank")||q.contains("banco")||q.contains("nubank")||q.equals("com.nu.production")||q.equals("br.com.intermedium")||q.contains("wallet")||q.contains("bitwarden")||q.contains("keepass")||q.contains("1password")||q.contains("password")||q.contains("authenticator")||q.contains("bradesco")||q.contains("itau")||q.contains("santander")||q.contains("caixa")||q.contains("picpay")||q.contains("mercadopago")||q.contains("systemui");
 }
 /** Classify actual operations, not descriptive content or age-rating text. */
 static boolean action(String label){
  String q=ScreenCommand.label(label).replaceFirst("^(?:botao (?:de )?|button )","");
  return q.matches("(?:senha|password|passcode|cvv|otp|pin code|codigo de verificacao|cartao de credito|credit card|permissao|permission|pagamento|payment|checkout|compra|purchase|transferencia|confirmar|confirm|permitir|allow|autorizar|authorize)")
   ||q.matches("(?:pagar|pay|comprar|buy|purchase|transferir|transfer|instalar|install|desinstalar|uninstall|apagar|excluir|delete|remover|erase|autorizar|authorize|permitir|allow|assinar|subscribe|publicar|postar|publish|enviar dinheiro|confirmar compra|confirmar pagamento|confirmar transferencia|confirm purchase|confirm payment)(?: .*)?")
   ||q.matches("(?:enviar mensagem|send message|enviar|send|assinatura|subscription)");
 }
 // Explicit prompts may describe a critical action behind a generic OK button.
 static boolean criticalPrompt(String text){
  String q=ScreenCommand.key(text);
  return q.matches("(?:confirmar|confirme|confirm|autorizar|autorize|authorize|permitir|permita|allow) (?:a |o |uma |um |the )?(?:compra|purchase|pagamento|payment|transferencia|transfer|exclusao|deletion|instalacao|installation|acesso|access|permissao|permission)(?:[ .:!?].*)?")
   ||q.matches("(?:deseja|voce quer|tem certeza que deseja|tem certeza de que deseja|are you sure you want to|do you want to) (?:pagar|comprar|transferir|excluir|apagar|desinstalar|instalar|autorizar|permitir|pay|buy|delete|uninstall|install|allow)(?:[ .:!?].*)?");
 }
 // A predicted control can be selected automatically only for ordinary navigation.
 static boolean inferredAction(String wanted,String label){
  return !label.trim().isEmpty()&&!action(label)&&!criticalPrompt(label)
   &&!TargetMatch.metadataOnly(label)&&!TargetMatch.conflictingTitle(ScreenCommand.label(wanted),label);
 }
 static boolean ratingLayout(int titles,int links,int oks,int other){return titles>0&&links==1&&oks==1&&other==0;}
 static boolean ratingTitle(String text){return ScreenCommand.key(text).matches("(?:classificacao(?: indicativa)? (?:[0-9]{1,2} anos|livre)|rated (?:for )?(?:ages? )?[0-9]{1,2}\\+?|age rating(?: [0-9]{1,2}\\+?)?)");}
 static boolean infoLink(String text){return ScreenCommand.key(text).matches("saiba mais|learn more|mais informacoes|more information");}
 static boolean ok(String text){return ScreenCommand.key(text).matches("ok|okay");}
 /** A visible app title mentioning a password manager is not a credential-entry screen. */
 static boolean credential(boolean password,boolean editable,String name,String metadata){
  if(password)return true;String n=ScreenCommand.key(name),m=ScreenCommand.key(metadata);
  if(editable&&(n+" "+m).matches(".*(senha|password|passcode|codigo de verificacao|verification code|credit card|cartao de credito|cvv|pin code|otp).*"))return true;
  return n.matches(".*(?:digite|insira|informe|introduza|enter|type|confirmar|confirme) (?:a |o |seu |sua |your )?(?:senha|password|passcode|codigo de verificacao|verification code|cvv|pin|otp).*")||n.matches("senha|password|codigo de verificacao|verification code|cvv|numero do cartao|credit card number|saldo bancario");
 }
}
