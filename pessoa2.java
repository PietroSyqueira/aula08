package construtor;

public class pessoa2 {
	public String nome;
	public int idade;//sobrecarga é o nome do conteudo
	
	public pessoa2() {
		nome = "nao informado";
		idade = 0;
	}
	public pessoa2(String nome, int idade) {
		this.nome = nome;
		this.idade = idade;
	}
}
