
public class RoupaPMG implements Item {

	private String descricao;
	private int quantidadeM, qunatidadeP, quantidadeG;
	private int estoqueMinimo, estoqueMaximo;

	public RoupaPMG(String descricao, int quantidadeM, int qunatidadeP, int quantidadeG, int estoqueMinimo,
			int estoqueMaximo) {
		
		if (estoqueMinimo < 1) {
            throw new IllegalArgumentException("O estoque mínimo deve ser pelo menos 1.");
        }

        if (estoqueMaximo <= estoqueMinimo) {
            throw new IllegalArgumentException("O estoque máximo deve ser maior que o estoque mínimo.");
        }

        if ((quantidadeM+qunatidadeP+quantidadeG)>estoqueMaximo) {
            throw new IllegalArgumentException("A quantidade inicial não pode exceder o estoque máximo.");
        }
        
		this.descricao = descricao;
		this.quantidadeM = quantidadeM;
		this.qunatidadeP = qunatidadeP;
		this.quantidadeG = quantidadeG;
		this.estoqueMinimo = estoqueMinimo;
		this.estoqueMaximo = estoqueMaximo;
		reposicaoEstoque();

	}
	@Override
	public String getDescricao() {
		return descricao;
	}

	public int getQuantidadeM() {
		return quantidadeM;
	}

	public int getQunatidadeP() {
		return qunatidadeP;
	}

	public int getQuantidadeG() {
		return quantidadeG;
	}

	public int getEstoqueMinimo() {
		return estoqueMinimo;
	}

	public int getEstoqueMaximo() {
		return estoqueMaximo;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public void setQuantidadeM(int quantidadeM) {
		this.quantidadeM = quantidadeM;
	}

	public void setQunatidadeP(int qunatidadeP) {
		this.qunatidadeP = qunatidadeP;
	}

	public void setQuantidadeG(int quantidadeG) {
		this.quantidadeG = quantidadeG;
	}

	public void setEstoqueMinimo(int estoqueMinimo) {
		this.estoqueMinimo = estoqueMinimo;
	}

	public void setEstoqueMaximo(int estoqueMaximo) {
		this.estoqueMaximo = estoqueMaximo;
	}

	public void reposicaoEstoque() {
		
		if (getQunatidadeP() < getEstoqueMinimo())
			setQunatidadeP(getEstoqueMaximo());
		
		if (getQuantidadeM() < getEstoqueMinimo())
			setQuantidadeM(getEstoqueMaximo());
		
		if (getQuantidadeG() < getEstoqueMinimo())
			setQuantidadeG(getEstoqueMaximo());

	}

	@Override
	public void venda(char tipo) {
		if (!Character.isLetter(tipo)) {
		    throw new RuntimeException("Digite apenas letras (P, M ou G).");
		}
		
		
		char controle = Character.toLowerCase(tipo);
		if(controle!='p' && controle!='m'  && controle!='g') {
			throw new RuntimeException("Digite um tamanho valido");
		}
		switch (controle) {
		case 'p':
			setQunatidadeP(getQunatidadeP() - 1);
			reposicaoEstoque();
			break;
		case 'm':
			setQuantidadeM(getQuantidadeM() - 1);
			reposicaoEstoque();
			break;
		case 'g':
			setQuantidadeG(getQuantidadeG()-1);
			reposicaoEstoque();
			break;
		

		}
		

	}

}
