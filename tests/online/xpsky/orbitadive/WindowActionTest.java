package online.xpsky.orbitadive;
import java.util.*;
final class WindowActionTest{
 static WindowChoice.W w(int id,int type,boolean f,boolean a){return new WindowChoice.W(id,type,f,a);}
 static void eq(int expected,int actual){if(expected!=actual)throw new AssertionError(expected+" != "+actual);}
 public static void main(String[]a){
 eq(1,WindowChoice.choose(Arrays.asList(w(2,2,true,true),w(1,1,false,false)),2));
 eq(1,WindowChoice.choose(Arrays.asList(w(3,4,false,true),w(1,1,true,false)),3));
 eq(0,WindowChoice.choose(Arrays.asList(w(9,3,true,true),w(1,1,false,false)),0));
 eq(1,WindowChoice.choose(Arrays.asList(w(1,4,false,true),w(4,1,false,true),w(5,1,false,false)),1));
 eq(-1,WindowChoice.choose(Arrays.asList(w(4,1,false,false),w(5,1,false,false)),0));
 eq(1,WindowChoice.choose(Arrays.asList(w(3,2,true,true),w(4,1,true,false),w(5,1,false,false)),3));
 if(!ScreenSafety.credential(true,false,"","")||!ScreenSafety.credential(false,true,"","Password input")||!ScreenSafety.credential(false,false,"Digite sua senha","")||ScreenSafety.credential(false,false,"Gerenciador de senhas",""))throw new AssertionError("credential");
 if(ContinuousListen.shouldRearm("Executando toque...")||!ContinuousListen.shouldRearm("Toque enviado ao alvo."))throw new AssertionError("gesture lifecycle");
 if(!ActionFeedback.diagnostic("Toque enviado ao alvo.").equals("Ação aceita pelo Android")||!ActionFeedback.diagnostic("Janela indisponível: Android não retornou o aplicativo.").equals("Janela do aplicativo indisponível"))throw new AssertionError("feedback");
 if(!ScreenCommand.search("Pesquisa.   "))throw new AssertionError("trailing space");
 if(!LaunchCommand.knownPackage("a Play Store.").equals("com.android.vending")||!LaunchCommand.knownPackage("Google Play").equals("com.android.vending")||!LaunchCommand.sameLabel("Google Play Store","play store","Google Play Store")||!LaunchCommand.knownPackage("aplicativo aleatório").isEmpty())throw new AssertionError("launch aliases");
 int added=0;
 for(String pkg:new String[]{"com.android.settings","com.android.systemui","com.miui.securitycenter","com.nu.production","com.bradesco","com.bankapp","com.wallet","com.android.chrome","online.xpsky.orbitadive"}){if(!ScreenSafety.launchAllowed(pkg))throw new AssertionError("App bloqueado "+pkg);added++;}
 for(String pkg:new String[]{"com.android.settings","com.android.systemui","com.miui.securitycenter","com.nu.production","com.bradesco"}){if(ScreenSafety.authorizationSurface(pkg))throw new AssertionError("Navegação bloqueada "+pkg);added++;}
 for(String pkg:new String[]{"com.android.permissioncontroller","com.google.android.permissioncontroller","com.android.packageinstaller"}){if(!ScreenSafety.authorizationSurface(pkg))throw new AssertionError("Autorização "+pkg);added++;}
 if(!ScreenSafety.localOnly("com.nu.production",false)||!ScreenSafety.localOnly("br.com.intermedium",false)||!ScreenSafety.localOnly("com.bradesco",false)||!ScreenSafety.localOnly("com.android.chrome",true)||ScreenSafety.localOnly("com.android.settings",false)||!LaunchCommand.knownPackage("configurações").equals("com.android.settings"))throw new AssertionError("Privacidade ou ajustes");added+=6;
 System.out.println("OK "+(18+added)+" window selection, privacy and action feedback checks");
 }
}
