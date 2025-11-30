
public abstract class Peca {
	protected String descricao;
	private int quantidade;
	private int estoqueMaximo;
	private int estoqueMinimo;
	public Peca(String descricao, int quantidade, int estoqueMaximo, int estoqueMinimo) {
		if (estoqueMinimo < 1) {
            throw new IllegalArgumentException("O estoque mínimo deve ser pelo menos 1.");
        }

        if (estoqueMaximo <= estoqueMinimo) {
            throw new IllegalArgumentException("O estoque máximo deve ser maior que o estoque mínimo.");
        }

        if (quantidade > estoqueMaximo) {
            throw new IllegalArgumentException("A quantidade inicial não pode exceder o estoque máximo.");
        }
		this.descricao = descricao;
		this.quantidade = quantidade;
		this.estoqueMaximo = estoqueMaximo;
		this.estoqueMinimo = estoqueMinimo;
	}
	
	public abstract void venda(char quantidade);
	
	public void reposicaoEstoque() {
		if(getQuantidade()<getEstoqueMinimo()) {
			setQuantidade(getEstoqueMaximo());
		}
	}
	
	
	public String getDescricao() {
		return descricao;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public int getEstoqueMaximo() {
		return estoqueMaximo;
	}

	public int getEstoqueMinimo() {
		return estoqueMinimo;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}

	public void setEstoqueMaximo(int estoqueMaximo) {
		this.estoqueMaximo = estoqueMaximo;
	}

	public void setEstoqueMinimo(int estoqueMinimo) {
		this.estoqueMinimo = estoqueMinimo;
	}
}
