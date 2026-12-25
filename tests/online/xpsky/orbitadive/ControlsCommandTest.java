package online.xpsky.orbitadive;
final class ControlsCommandTest{
 public static void main(String[] a){int n=0;
 for(String s:new String[]{"mostrar número","mostrar números","mostre os números","mostra número","exibir numeração","ative a numeração"}){if(!ControlsCommand.showNumbers(s))throw new AssertionError(s);n++;}
 for(String s:new String[]{"mostrar mensagem","número dois","mostrar números de telefone"}){if(ControlsCommand.showNumbers(s))throw new AssertionError(s);n++;}
 String[] words={"um","dois","número três","toque no número dez","clique no número vinte e três","setenta e nove","80","selecione número 14","duas"};
 int[] values={1,2,3,10,23,79,80,14,2};for(int i=0;i<words.length;i++){if(ControlsCommand.number(words[i],true)!=values[i])throw new AssertionError(words[i]);n++;}
 for(String s:new String[]{"0","81","oi","número zero","toque no número 100"}){if(ControlsCommand.number(s,true)!=-1)throw new AssertionError(s);n++;}
 if(ControlsCommand.number("dois",false)!=-1||ControlsCommand.number("número dois",false)!=2)throw new AssertionError();n++;
 for(String s:new String[]{"enviar","enter","ok","pressione enter","aperte o OK","envie","dá enter"}){if(!ControlsCommand.submit(s))throw new AssertionError(s);n++;}
 for(String s:new String[]{"enviar dinheiro","confirmar compra","instalar","ok para pagar","apagar"}){if(ControlsCommand.submit(s))throw new AssertionError(s);n++;}
 for(String s:new String[]{"pagar","Confirmar compra","Instalar app","Delete account","Permissão","Senha","Publicar post"}){if(!ControlsCommand.blocked(s)||ControlsCommand.submitScore(s,false)!=0)throw new AssertionError(s);n++;}
 if(ControlsCommand.submitScore("Pesquisar apps e jogos",true)<=ControlsCommand.submitScore("OK",true)||ControlsCommand.submitScore("Enviar mensagem",false)<=0||!ControlsCommand.searchField("search_input")||ControlsCommand.searchField("mensagem"))throw new AssertionError();n++;
 System.out.println("OK "+n+" number and Enter command checks");
 }
}
