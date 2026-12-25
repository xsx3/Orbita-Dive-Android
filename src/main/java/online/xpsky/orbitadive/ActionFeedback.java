package online.xpsky.orbitadive;
final class ActionFeedback{
 static boolean busy(String s){return s.startsWith("Ouvindo")||s.startsWith("Transcrevendo")||s.startsWith("Procurando")||s.startsWith("Executando");}
 static boolean show(String s){return !s.startsWith("Ouvindo")&&!s.equals("Pronto.")&&!s.startsWith("Transcrevendo")&&!s.startsWith("Pausado");}
 static String diagnostic(String s){
  if(s.startsWith("Procurando"))return "Procurando alvo";
  if(s.startsWith("Executando"))return "Executando";
  if(s.startsWith("Confirme")||s.startsWith("Confira")||s.startsWith("Há dois"))return "Aguardando confirmação";
  if(s.startsWith("Toque realizado")||s.startsWith("Toque enviado")||s.startsWith("Enter realizado")||s.startsWith("Rolagem")||s.startsWith("Texto inserido")||s.startsWith("Texto apagado")||s.startsWith("Limpeza solicitada")||s.startsWith("O campo já está vazio")||s.startsWith("Início")||s.startsWith("Voltei")||s.startsWith("Recentes")||s.startsWith("Abrindo")||s.startsWith("Aplicativo aberto")||s.startsWith("Aplicativo já aberto")||s.startsWith("Gaveta aberta")||s.startsWith("Gaveta já aberta")||s.startsWith("Opção ")||s.startsWith("Gesto para abrir gaveta")||s.startsWith("Diga toque"))return "Ação aceita pelo Android";
  if(s.startsWith("Tela protegida"))return "Tela protegida";
  if(s.startsWith("Janela indisponível"))return "Janela do aplicativo indisponível";
  if(s.startsWith("Visão:"))return "Erro do motor de visão";
  if(s.startsWith("Transcrição:"))return "Erro de transcrição";
  if(s.startsWith("A tela mudou")||s.startsWith("Alvo não disponível"))return "Tela/alvo mudou";
  if(s.startsWith("Ação sensível")||s.startsWith("Alvo sensível"))return "Ação protegida";
  if(s.startsWith("Diga o nome"))return "Comando sem alvo";
  if(s.startsWith("Não encontrei")||s.startsWith("Nenhum alvo"))return "Alvo não encontrado";
  if(s.startsWith("O controle não respondeu")||s.startsWith("Toque não realizado")||s.startsWith("Não consegui"))return "Android recusou ação";
  if(s.startsWith("Captura bloqueada")||s.startsWith("Captura indisponível"))return "Captura indisponível";
  return show(s)?"Aviso na sessão":"Aguardando";
 }
}
