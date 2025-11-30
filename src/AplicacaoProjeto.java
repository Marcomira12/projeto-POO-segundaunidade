
import java.util.Scanner;

public class AplicacaoProjeto {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		Item[] vetor = {
			    new Acessorios("Pulseira", 10, 20, 5),
			    new RoupaTamanhoUnico("Saída de Praia", 8, 15, 3),
			    new RoupaPMG("Camisa", 5, 4, 6, 2, 15),
			    new Acessorios("Cinto", 12, 25, 6),
			    new RoupaPMG("Vestido", 3, 4, 5, 2, 16)
			};
		
		int op;
		do{
			for(int i=0;i<vetor.length;i++) {
				System.out.println(i+"- "+vetor[i].getDescricao());
			}
			System.out.println("5 - Sair do Sistema");
			op=sc.nextInt();
			sc.nextLine();
			switch(op) {
			case 0:
				try {
					System.out.println("Digite a quantidade para comprar");				
					vetor[0].venda(sc.next().charAt(0));
					}catch(RuntimeException e) {
						System.out.println(e.getMessage());
					}
			case 1:
				try {
				
				vetor[1].venda('1');
				}catch(RuntimeException e) {
					System.out.println(e.getMessage());
				}
				break;
			case 2:
				try {
					System.out.println("Digite o tamanho da Roupa");				
					vetor[2].venda(sc.next().charAt(0));
					System.out.println("Venda realizada");
				}catch(RuntimeException e) {
					System.out.println(e.getMessage());
				}
				break;
			case 3:
				try {
				System.out.println("Digite a quantidade para comprar");				
				vetor[3].venda(sc.next().charAt(0));
				}catch(RuntimeException e) {
					System.out.println(e.getMessage());
				}
				break;
			case 4:
				try {
					System.out.println("Digite o tamanho da Roupa");				
					vetor[4].venda(sc.next().charAt(0));
					System.out.println("Venda realizada");
				}catch(RuntimeException e) {
					System.out.println(e.getMessage());
				}
				break;
			case 5:
				System.out.println("Saindo ..");
				break;
			default:
				System.out.println("Digite um número correto");
				break;
			}
			
		}while(op!=5);
		sc.close();
	}
}
