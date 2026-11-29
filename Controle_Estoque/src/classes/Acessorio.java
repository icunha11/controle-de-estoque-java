package classes;
import java.util.Scanner;
import java.util.InputMismatchException;
import interfaces.Item;

public class Acessorio extends Peca implements Item {
	
	public Acessorio(String descricao, int quantidade, int estoqueMinimo, int estoqueMaximo) {
		super(descricao,quantidade,estoqueMinimo,estoqueMaximo);
	}
		
		@Override
	public void venda() {
		int quantidadeVendida;
		Scanner sc = new Scanner(System.in);
		
		
		try {
			System.out.println("Digite a quantidade vendida de " + getDescricao() + ": ");
			quantidadeVendida = sc.nextInt();
			
			if (quantidadeVendida > 0 && quantidadeVendida <= getQuantidade() ) {
				setQuantidade(getQuantidade() - quantidadeVendida);
			} else {
				System.out.println("Quantidade inválida ou estoque insuficiente!");
			}
		} catch (InputMismatchException e) {
			System.out.println("Erro: Digite apenas números inteiros!");
		} 
		
		
		
	}
	
	
}
