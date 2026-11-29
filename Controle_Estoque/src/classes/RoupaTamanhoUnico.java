package classes;
import interfaces.Item;

public class RoupaTamanhoUnico extends Peca implements Item{
	
	public RoupaTamanhoUnico(String descricao, int quantidade, int estoqueMinimo, int estoqueMaximo) {
		super(descricao,quantidade,estoqueMinimo,estoqueMaximo);
	}
	
	@Override
	public void venda() {
		
		if (getQuantidade() > 0) {
			setQuantidade(getQuantidade() - 1);
		}  else {
			System.out.println("Estoque esgotado para " + getDescricao() + "!");
		}
		
	}
}
