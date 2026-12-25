package online.xpsky.orbitadive;
import java.text.Normalizer;
import java.util.Locale;
final class ScreenCommand{
 static String key(String s){return Normalizer.normalize(s.toLowerCase(Locale.ROOT),Normalizer.Form.NFD).replaceAll("\\p{M}","").trim().replaceAll("[!?.,:]+$","").replaceAll("\\s+"," ").trim();}
 static boolean search(String s){String q=key(s).replaceFirst("^(?:abra|abre|abrir|mostre|mostrar|va (?:para|em)|toque|toca|clique|clica|selecione|pressione) +","").replaceFirst("^(?:no|na|em|a|o) +","").replaceFirst("^(?:campo|barra|aba|botao) (?:de |da |do )?","");return q.matches("pesquisa|pesquisar|pesquise|busca|buscar|busque|procura|procurar|procure|search|lupa");}
 static int searchScore(String s){String q=key(s);if(q.matches("pesquisar|pesquisa|buscar|busca|search"))return 100;if(q.matches("lupa|abrir pesquisa|abrir busca|open search|botao pesquisar|botao de pesquisa|botao de busca"))return 95;if(q.matches("(?:pesquisar|buscar|search)(?: por)? (?:apps(?: e jogos)?|aplicativos(?: e jogos)?|jogos|apps & games|apps and games|na play store|nesta loja|aqui|na loja)"))return 90;if(q.matches("(?:campo|barra|aba) (?:de |da )?(?:pesquisa|busca|search)"))return 85;return 0;}
 static boolean explicitTap(String s){return key(s).matches("^(toque|toca|clicar|clique|clica|selecione|selecionar|pressione|aperte|aperta) .+");}
 static String label(String s){String q=key(s);if(explicitTap(q))return q.substring(q.indexOf(' ')+1).replaceFirst("^(em |no |na |o |a )","");return q.replaceFirst("^(o |a )","");}
 static boolean bare(String s){String q=key(s);return q.length()>=3&&q.length()<=55&&q.split(" ").length<=5&&!q.matches("oi|ola|sim|nao|ok|okay|obrigado|obrigada|valeu|ta bom|beleza|bom dia|boa noite|boa tarde|certo|isso|entendi|vai|pera|espera|teste|testando");}
 static boolean commonTarget(String s){return key(s).matches("(?:a |o )?(?:menu|mais opcoes|inicio|home|perfil|conta|biblioteca|categorias|notificacoes|favoritos|historico|downloads|configuracoes|ajustes|explorar|jogos|apps|aplicativos|mensagens|conversas|chats|contatos|camera|galeria|arquivos|musicas|videos|reproduzir|pausar|play|pause|fechar|avancar|proximo|anterior)");}
}
