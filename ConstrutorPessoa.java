package construtor;

public class ConstrutorPessoa {
	public static void main(String[] args) {
		
		pessoa jogador1 = new pessoa ("messi", 36, 1.67);
		pessoa jogador2 = new pessoa ("Pietro", 16, 2.1);
		pessoa jogador3 = new pessoa ("Alisson", 36, 2.2);
		
		System.out.println("Jogador 1");
		System.out.println(jogador1.getNome());
		System.out.println(jogador1.getIdade());
		System.out.println(jogador1.getaltura());
		
		
		
		System.out.println("------------------");
		System.out.println("Jogador 2");
		System.out.println(jogador2.getNome());
		System.out.println(jogador2.getIdade());
		System.out.println(jogador2.getaltura());
		
		System.out.println("------------------");
		System.out.println("Jogador 3");
		System.out.println(jogador3.getNome());
		System.out.println(jogador3.getIdade());
		System.out.println(jogador3.getaltura());
	}
}
