
public class RoupaTamanhoUnico extends Peca implements Item {

	public RoupaTamanhoUnico(String descricao, int quantidade, int estoqueMaximo, int estoqueMinimo) {
		super(descricao, quantidade, estoqueMaximo, estoqueMinimo);
		
	}

	public String getDescricao(){
		return descricao;
	}
	
	@Override
	public void venda(char quantidade) {
		if (Character.isDigit(quantidade)) {
			int numericValue = Character.getNumericValue(quantidade);
			if (numericValue == 1) {
				setQuantidade(getQuantidade() - numericValue);
			} else {
				throw new RuntimeException("Deverá ocorrer somente uma venda ");
			}
			reposicaoEstoque();
			System.out.println("venda realizada");
		} else {
			System.out.println("Digite uma quantidade numérica válida.");
		}

	}

	
	
	
}
