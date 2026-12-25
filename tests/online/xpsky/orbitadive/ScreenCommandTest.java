package online.xpsky.orbitadive;
final class ScreenCommandTest {
 public static void main(String[] args){
 int n=0;
 for(String s:new String[]{"pesquisa","Pesquisa!","pesquisar","pesquise","buscar","busca","lupa","abre pesquisa","abra a pesquisa","toque na barra de pesquisa","clique em buscar","pressione o botão de pesquisa"}){if(!ScreenCommand.search(s))throw new AssertionError(s);n++;}
 for(String s:new String[]{"pesquisa whatsapp","instalar","comprar","enviar","pesquisa de mercado","procure senha"}){if(ScreenCommand.search(s))throw new AssertionError(s);n++;}
 for(String s:new String[]{"Pesquisar","Buscar","Search","Pesquisar apps e jogos","Search apps & games","Pesquisar aplicativos e jogos","Barra de pesquisa","Lupa","Botão de pesquisa"}){if(ScreenCommand.searchScore(s)<=0)throw new AssertionError(s);n++;}
 for(String s:new String[]{"Instalar","Comprar","Pesquisar pagamento","Enviar","Pesquisa de mercado","Jogo de pesquisa"}){if(ScreenCommand.searchScore(s)!=0)throw new AssertionError(s);n++;}
 if(!ScreenCommand.explicitTap("Aperte o menu")||!ScreenCommand.label("Aperte o menu").equals("menu"))throw new AssertionError();n++;
 if(!ScreenCommand.bare("biblioteca")||!ScreenCommand.commonTarget("notificações")||ScreenCommand.bare("tá bom")||ScreenCommand.bare("obrigado"))throw new AssertionError();n++;
 System.out.println("OK "+n+" natural screen-command checks");
 }
}
