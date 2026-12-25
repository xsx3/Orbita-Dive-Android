package online.xpsky.orbitadive;
final class LaunchCommand{
 static String canonical(String s){return ScreenCommand.key(s).replaceFirst("^(o |a )","");}
 static String knownPackage(String s){String q=canonical(s);if(q.matches("configuracoes|ajustes|settings|configuracoes do android|configuracoes do celular"))return "com.android.settings";if(q.matches("play store|playstore|google play|google play store|loja play store|loja do google|loja google play"))return "com.android.vending";if(q.matches("youtube|you tube"))return "com.google.android.youtube";if(q.equals("spotify"))return "com.spotify.music";if(q.matches("chrome|google chrome"))return "com.android.chrome";if(q.matches("whatsapp|whats app"))return "com.whatsapp";if(q.equals("telegram"))return "org.telegram.messenger";return "";}
 static boolean sameLabel(String candidate,String requested,String actual){String a=canonical(candidate),b=canonical(requested),c=canonical(actual);if(a.equals(b)||a.equals(c))return true;String p=knownPackage(a);return !p.isEmpty()&&p.equals(knownPackage(b));}
}
