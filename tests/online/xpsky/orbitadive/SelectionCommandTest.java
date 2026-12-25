package online.xpsky.orbitadive;
import java.util.*;
final class SelectionCommandTest{
 static OptionOrder.C c(int id,String group,int row,int col,int x,int y,int w,int h,String label){return new OptionOrder.C(id,group,3,row,col,x,y,w,h,label);}
 public static void main(String[] a){int n=0;
 for(String s:new String[]{"apagar um texto todo","apaga o texto todo","apague todo o texto","limpar campo","limpe todo o conteúdo do campo","apagar tudo","apague tudo que eu digitei","remova o texto inteiro","apaga o que está escrito","apague tudo do campo"}){if(!SelectionCommand.clearText(s))throw new AssertionError(s);n++;}
 for(String s:new String[]{"apagar todos os arquivos","apagar conta","excluir conversa","apagar mensagem enviada","limpar dados","delete cartão","apagar fotos"}){if(SelectionCommand.clearText(s))throw new AssertionError(s);n++;}
 String[] words={"primeira opção","segunda opção","clique na primeira opção","selecione a segunda","terceiro item","abra a quarta opção","opção 5ª","décima sugestão"};int[] expected={1,2,1,2,3,4,5,10};for(int i=0;i<words.length;i++){if(SelectionCommand.ordinal(words[i])!=expected[i])throw new AssertionError(words[i]);n++;}
 if(SelectionCommand.ordinal("segundo plano")!=0||SelectionCommand.ordinal("segunda opção de compra")!=0)throw new AssertionError();n+=2;
 List<OptionOrder.C> list=Arrays.asList(c(8,"list",1,0,0,180,300,60,"Facebook"),c(9,"list",0,0,0,100,300,60,"WhatsApp"),c(10,"list",0,0,15,110,60,18,"4,7 estrelas"),c(11,"list",2,0,0,270,300,60,"Instagram"),c(12,"list",-1,-1,0,5,200,50,"Pesquisa"));
 if(OptionOrder.choose(list,1)!=9||OptionOrder.choose(list,2)!=8||OptionOrder.choose(list,3)!=11||OptionOrder.choose(list,4)!=-1)throw new AssertionError("ordered list");n+=4;
 List<OptionOrder.C> grid=Arrays.asList(c(6,"grid",0,1,160,100,130,130,"Segundo"),c(5,"grid",0,0,10,102,130,130,"Primeiro"));if(OptionOrder.choose(grid,1)!=5||OptionOrder.choose(grid,2)!=6)throw new AssertionError("grid");n+=2;
 List<OptionOrder.C> amb=new ArrayList<>(list);amb.add(c(20,"other",0,0,0,350,200,40,"Outro"));amb.add(c(21,"other",1,0,0,400,200,40,"Outro 2"));if(OptionOrder.choose(amb,2)!=-1)throw new AssertionError("ambiguity");n++;
 List<OptionOrder.C> unindexed=Arrays.asList(c(2,"grid",-1,-1,160,101,100,100,"B"),c(1,"grid",-1,-1,10,110,100,100,"A"),c(3,"grid",-1,-1,10,250,100,100,"C"));if(OptionOrder.choose(unindexed,1)!=1||OptionOrder.choose(unindexed,2)!=2||OptionOrder.choose(unindexed,3)!=3)throw new AssertionError("visual rows");n+=3;
 System.out.println("OK "+n+" focused clear and ordinal option checks");
 }
}
