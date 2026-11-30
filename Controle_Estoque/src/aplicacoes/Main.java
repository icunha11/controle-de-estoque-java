package aplicacoes;
import classes.*;
import interfaces.Item;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       Item[] itens = new Item[5];
       itens[0]= new Acessorio("brinco",10,2,50);
       itens[1]= new Acessorio("anel",10,2,50);
       itens[2]= new RoupaTamanhoUnico("Calça Jeans",25,5,100);
       itens[3]= new RoupaTamanhoUnico("Moletom",12,10,100);
       itens[4]= new RoupaPMG("Camisa do Bahia",20,50,70,40,200);
       int selecao=0;

       do {
           System.out.println("---Escolha uma opção------");
           System.out.println("0-" + itens[0].getDescricao() + "\n" +
                   "1-" + itens[1].getDescricao() + "\n" +
                   "2-" + itens[2].getDescricao() + "\n" +
                   "3-" + itens[3].getDescricao() + "\n" +
                   "4-" + itens[4].getDescricao() + "\n" +
                   "5-Sair do sistema\n");

           try{
               selecao = sc.nextInt();

               if (selecao>5 || selecao<0){
                   throw new Exception("Erro:opcão inválida!");
               }
               switch (selecao){
                   case 0:
                       itens[0].venda();
                       itens[0].mostrarEstoque();
                       itens[0].reposicaoEstoque();

                       break;
                   case 1:
                       itens[1].venda();
                       itens[1].mostrarEstoque();
                       itens[1].reposicaoEstoque();

                       break;
                   case 2:
                       itens[2].venda();
                       itens[2].mostrarEstoque();
                       itens[2].reposicaoEstoque();

                       break;
                   case 3:
                       itens[3].venda();
                       itens[3].mostrarEstoque();
                       itens[3].reposicaoEstoque();

                       break;
                   case 4:
                       itens[4].venda();
                       itens[4].mostrarEstoque();
                       itens[4].reposicaoEstoque();

                       break;
                   case 5:
                	   System.out.println("---Estoque Final---");
                	   for (int i = 0; i < itens.length; i++) {
                		   itens[i].mostrarEstoque();
                	   }
                       System.out.println("programa encerrado");
                       break;


               }
           } catch (InputMismatchException e) {
               System.out.println("Erro: digite apenas números!");
               sc.nextLine();

           } catch (Exception e) {
               System.out.println(e.getMessage());
           }
       }while(selecao!=5);

   }

}
