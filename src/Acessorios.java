
public class Acessorios extends Peca implements Item{

	

	public Acessorios(String descricao, int quantidade, int estoqueMaximo, int estoqueMinimo) {
		super(descricao, quantidade, estoqueMaximo, estoqueMinimo);
	}

	@Override
	public void venda(char valor) {
		if (!Character.isDigit(valor)) {
            throw new RuntimeException("Digite um número válido para quantidade.");
        }

        int quantidade = Character.getNumericValue(valor);

        if (quantidade <= 0) {
            throw new RuntimeException("Quantidade deve ser maior que zero.");
        }

        if (quantidade > getQuantidade()) {
            throw new RuntimeException("Quantidade insuficiente em estoque.");
        }

        setQuantidade(getQuantidade() - quantidade);
        reposicaoEstoque();
		
	}

	

	

	

	

}
