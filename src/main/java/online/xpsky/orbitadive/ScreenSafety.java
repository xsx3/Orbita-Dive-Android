package online.xpsky.orbitadive;
final class ScreenSafety {
 /** A visible app title mentioning a password manager is not a credential-entry screen. */
 static boolean credential(boolean password,boolean editable,String name,String metadata){
  if(password)return true;String n=ScreenCommand.key(name),m=ScreenCommand.key(metadata);
  if(editable&&(n+" "+m).matches(".*(senha|password|passcode|codigo de verificacao|verification code|credit card|cartao de credito|cvv|pin code|otp).*"))return true;
  return n.matches(".*(?:digite|insira|informe|introduza|enter|type|confirmar|confirme) (?:a |o |seu |sua |your )?(?:senha|password|passcode|codigo de verificacao|verification code|cvv|pin|otp).*")||n.matches("senha|password|codigo de verificacao|verification code|cvv|numero do cartao|credit card number|saldo bancario");
 }
}
