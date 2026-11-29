package classes;
import interfaces.Item;

import java.util.Scanner;

public class RoupaPMG implements Item{
	
	private String descricao;
	private int quantidadeP;
	private int quantidadeM;
	private int quantidadeG;
	private int estoqueMinimo;
	private int estoqueMaximo;
	
	public RoupaPMG(String descricao, int quantidadeP, int quantidadeM, int quantidadeG, int estoqueMinimo, int estoqueMaximo) {
        this.descricao = descricao;
        this.quantidadeP = quantidadeP;
        this.quantidadeM = quantidadeM;
        this.quantidadeG = quantidadeG;
        this.estoqueMinimo = estoqueMinimo;
        this.estoqueMaximo = estoqueMaximo;
    }
	
	
	
	
	
	public String getDescricao() {
		return descricao;
	}





	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}





	public int getQuantidadeP() {
		return quantidadeP;
	}





	public void setQuantidadeP(int quantidadeP) {
		this.quantidadeP = quantidadeP;
	}





	public int getQuantidadeM() {
		return quantidadeM;
	}





	public void setQuantidadeM(int quantidadeM) {
		this.quantidadeM = quantidadeM;
	}





	public int getQuantidadeG() {
		return quantidadeG;
	}





	public void setQuantidadeG(int quantidadeG) {
		this.quantidadeG = quantidadeG;
	}





	public int getEstoqueMinimo() {
		return estoqueMinimo;
	}





	public void setEstoqueMinimo(int estoqueMinimo) {
		this.estoqueMinimo = estoqueMinimo;
	}





	public int getEstoqueMaximo() {
		return estoqueMaximo;
	}





	public void setEstoqueMaximo(int estoqueMaximo) {
		this.estoqueMaximo = estoqueMaximo;
	}





	public void venda() {
		Scanner sc = new Scanner(System.in);
		String tamanho;
		
		try {
			
			System.out.print("Digite o tamanho desejado para " + descricao + " (P, M ou G): ");
			tamanho = sc.next().trim().toUpperCase();
			
			switch(tamanho) {
			
			case "P":
				if (quantidadeP > 0) {
					quantidadeP --;
				} else {
					 System.out.println("Estoque P esgotado!");
				}
				break;
				
			case "M":
				if (quantidadeM > 0) {
					quantidadeM --;
				} else {
					 System.out.println("Estoque M esgotado!");
				}
				break;
				
			case "G":
				if (quantidadeG > 0) {
					quantidadeG --;
				} else {
					 System.out.println("Estoque G esgotado!");
				}
				break;
			default:
                throw new IllegalArgumentException("Tamanho inválido! Digite apenas P, M ou G.");
			}
		} catch (IllegalArgumentException e) {
			 System.out.println("Erro: " + e.getMessage());
		}
		
		
		
	}
	
	 @Override
	    public void reposicaoEstoque() {
	        if (this.quantidadeP < this.estoqueMinimo) {
	            this.quantidadeP = this.estoqueMaximo;
	            System.out.println("Estoque P de " + this.descricao + " reposto para o máximo (" + this.estoqueMaximo + ").");
	        }
	        if (this.quantidadeM < this.estoqueMinimo) {
	            this.quantidadeM = this.estoqueMaximo;
	            System.out.println("Estoque M de " + this.descricao + " reposto para o máximo (" + this.estoqueMaximo + ").");
	        }
	        if (this.quantidadeG < this.estoqueMinimo) {
	            this.quantidadeG = this.estoqueMaximo;
	            System.out.println("Estoque G de " + this.descricao + " reposto para o máximo (" + this.estoqueMaximo + ").");
	        }
	    }
	 
	 @Override
	    public void mostrarEstoque() {
	        System.out.println(descricao + " - Estoque P: " + quantidadeP + " | M: " + quantidadeM + " | G: " + quantidadeG);
	    }
	
}
