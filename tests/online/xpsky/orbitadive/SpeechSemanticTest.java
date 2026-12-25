package online.xpsky.orbitadive;
final class SpeechSemanticTest{
 public static void main(String[] a){int n=0;
 LatestSpeechQueue<String> q=new LatestSpeechQueue<>(2);if(!q.offer("A")||!q.offer("B")||q.offer("C")||q.offer("D")||q.running()!=2||!"D".equals(q.finished())||q.running()!=2||q.finished()!=null||q.running()!=1||q.finished()!=null||q.running()!=0)throw new AssertionError("bounded queue");n+=5;
 for(String s:new String[]{"barra de endereço","clique na barra de endereços","abrir a barra de URL","omnibox","selecione o campo de URL","barra de pesquisa do navegador"}){if(!SemanticControl.address(s)||!SpeechIntent.recognized(s))throw new AssertionError(s);n++;}
 if(SemanticControl.address("pesquisar gatos")||SemanticControl.addressScore("com.android.chrome","Google","page_search",true,false)!=0||SemanticControl.addressScore("com.android.chrome","https://example.com","com.android.chrome:id/url_bar",true,true)<120||SemanticControl.addressScore("com.brave.browser","Pesquisar ou digitar URL","",true,true)<120||SemanticControl.addressScore("org.mozilla.firefox","Search or type web address","",true,false)<120||SemanticControl.addressScore("org.example.app","Pesquisar","url_bar",true,true)!=0)throw new AssertionError("address");n+=6;
 for(String s:new String[]{"abrir a Play Store","clique em Facebook","primeira opção","opção 2","enviar","abrir gaveta de apps","apagar o texto todo","mostrar número","três pontinhos","alternador de abas"}){if(!SpeechIntent.recognized(s))throw new AssertionError(s);n++;}
 for(String s:new String[]{"oi","boa noite","música tocando no fundo","obrigado","ah"}){if(SpeechIntent.recognized(s))throw new AssertionError(s);n++;}
 if(!SpeechIntent.fatal("API retornou HTTP 401")||SpeechIntent.fatal("falha de conexão")||SpeechIntent.fatal("HTTP 429")||SemanticControl.aliasScore("menu","Mais opções")<=0||SemanticControl.aliasScore("tabs","Tab switcher")<=0)throw new AssertionError("recovery");n+=5;
 System.out.println("OK "+n+" speech queue and semantic control checks");
 }
}
