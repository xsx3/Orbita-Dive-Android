package online.xpsky.orbitadive;
final class LauncherNavigationTest{
 public static void main(String[] a){int n=0;
 for(String s:new String[]{"abrir gaveta de apps","puxe a gaveta de aplicativos","abre a gaveta","mostrar todos os apps","gaveta de apps","app drawer","mostrar lista de aplicativos"}){if(!LauncherNavigation.drawer(s))throw new AssertionError(s);n++;}
 for(String s:new String[]{"abrir WhatsApp","abrir app","apagar apps","instalar apps","mostrar número"}){if(LauncherNavigation.drawer(s))throw new AssertionError(s);n++;}
 if(!LauncherNavigation.drawerMarker("Pesquisar por apps")||!LauncherNavigation.tabs("Pessoal","Trabalho")||LauncherNavigation.drawerMarker("Pesquisar na web"))throw new AssertionError("drawer markers");n+=3;
 String[] first={"opção 1","opção um","primeira opção","WhatsApp 1","selecione a primeira opção","1"},second={"opção 2","opção dois","segunda opção","WhatsApp 2","clique na segunda opção","2"};
 for(String s:first){if(LauncherNavigation.choice(s,"WhatsApp")!=1)throw new AssertionError(s);n++;}
 for(String s:second){if(LauncherNavigation.choice(s,"WhatsApp")!=2)throw new AssertionError(s);n++;}
 for(String s:new String[]{"opção 3","WhatsApp Business","autorizar","confirmar compra","instalar"}){if(LauncherNavigation.choice(s,"WhatsApp")!=0)throw new AssertionError(s);n++;}
 if(!LauncherNavigation.chooserTitle("Selecionar app")||LauncherNavigation.chooserTitle("Permitir acesso")||!LauncherNavigation.sameChoices("WhatsApp","WhatsApp (app duplo)")||LauncherNavigation.sameChoices("WhatsApp","WhatsApp Business")||!LauncherNavigation.trustedResolverPackage("com.miui.securitycenter")||LauncherNavigation.trustedResolverPackage("com.android.permissioncontroller"))throw new AssertionError("resolver safety");n+=6;
 System.out.println("OK "+n+" drawer and dual-app chooser checks");
 }
}
