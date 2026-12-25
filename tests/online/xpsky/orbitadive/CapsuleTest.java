package online.xpsky.orbitadive;
final class CapsuleTest{
 public static void main(String[] a){String[][] cases={{"Ouvindo...","Ouvindo"},{"Transcrevendo...","Transcrevendo"},{"Procurando o alvo...","Analisando"},{"Confirme: Buscar","Confirme"},{"Confira o alvo destacado. Diga confirmar alvo.","Confirme"},{"Cancelado. Pronto.","Cancelado"},{"Abrindo YouTube","Abrindo"},{"Diga toque no número desejado.","Números"},{"Toque realizado: Buscar","Concluído"},{"Transcrição: API retornou HTTP 429","Ver aviso"},{"Tela protegida ou indisponível.","Ver aviso"},{"Órbita • pronto","Órbita"}};
 for(String[] t:cases)if(!CapsuleState.label(t[0]).equals(t[1]))throw new AssertionError(t[0]);
 if(CapsuleState.ICON_DP+CapsuleState.LABEL_MAX_DP+2*CapsuleState.PADDING_DP>145)throw new AssertionError("capsule too wide");
 if(!CapsuleState.showDetail("Confirme: Buscar")||!CapsuleState.showDetail("Visão: falha.")||CapsuleState.showDetail("Ouvindo..."))throw new AssertionError("toast rules");
 System.out.println("OK 16 capsule checks (labels, compact layout bounds and details)");
 }
}
