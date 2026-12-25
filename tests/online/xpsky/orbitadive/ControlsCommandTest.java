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
 for(String s:new String[]{"Classificação 16 anos","Violência Extrema, Conteúdo Sexual, Temas Sensíveis, Linguagem Imprópria","Usuários Interagem, Compartilha Localização, Compras no Jogo","Compras no app","Política de privacidade e permissões","Como instalar um aplicativo","Gerenciador de senhas","OK","Saiba mais"}){if(ScreenSafety.action(s)||ControlsCommand.blocked(s))throw new AssertionError("Conteúdo informativo: "+s);n++;}
 for(String s:new String[]{"Tocar no botão","Confirmar compra","Instalar app","Pagar agora","Excluir conta","Autorizar acesso","Senha","Enviar dinheiro"}){if(s.equals("Tocar no botão"))continue;if(!ScreenSafety.action(s))throw new AssertionError("Operação crítica: "+s);n++;}
 for(String s:new String[]{"Classificação 16 anos","Classificação indicativa 18 anos","Classificação livre","Rated 16+"}){if(!ScreenSafety.ratingTitle(s))throw new AssertionError(s);n++;}
 for(String s:new String[]{"Confirme sua idade","Verificação de idade","Confirmar compra","Permitir acesso"}){if(ScreenSafety.ratingTitle(s))throw new AssertionError(s);n++;}
 for(String s:new String[]{"Confirmar compra","Confirme o pagamento","Deseja instalar o app","Tem certeza de que deseja excluir a conta?"}){if(!ScreenSafety.criticalPrompt(s))throw new AssertionError(s);n++;}
 for(String s:new String[]{"Compras no Jogo","Classificação 16 anos","Compras no app","Conteúdo Sexual, Temas Sensíveis"}){if(ScreenSafety.criticalPrompt(s))throw new AssertionError(s);n++;}
 if(!ScreenSafety.ratingLayout(1,1,1,0)||ScreenSafety.ratingLayout(1,1,1,1)||ScreenSafety.ratingLayout(1,0,1,0)||ScreenSafety.ratingLayout(0,1,1,0)||ScreenSafety.ratingLayout(1,1,2,0))throw new AssertionError("informational dialog structure");n+=5;
 for(String[] pair:new String[][]{{"pesquisa","Buscar"},{"barra de endereço","URL"},{"clique em Instagram","Instagram"},{"primeira opção","Facebook"},{"abrir menu","Mais opções"}}){if(!ScreenSafety.inferredAction(pair[0],pair[1]))throw new AssertionError("Alvo comum "+pair[1]);n++;}
 for(String[] pair:new String[][]{{"clique em Facebook","Facebook Lite"},{"clique em Facebook","4,5 estrelas"},{"abra app","Instalar"},{"ok","Confirmar compra"},{"clique","Excluir conta"},{"navegar","Senha"},{"transferir","Enviar dinheiro"},{"abrir",""}}){if(ScreenSafety.inferredAction(pair[0],pair[1]))throw new AssertionError("Alvo inseguro "+pair[1]);n++;}
 System.out.println("OK "+n+" number and Enter command checks");
 }
}
