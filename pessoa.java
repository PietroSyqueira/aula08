package construtor;

 class pessoa {
	private String nome;
	private int idade;
	private double altura;

	// Construtor padrao é criado mesmo que nao explicidado:
	public pessoa(String nome, double altura) {
		this.nome = nome;
		this.altura = altura;
	}

	public pessoa(String string, double altura, int idade) {
		this.altura = altura;
	}

	public pessoa(String nome, int idade, double altura) {
		this.nome = nome;
		this.idade = idade;
		this.altura = altura;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public double getaltura() {
		return altura;
	}

	public void setaltura(double altura) {
		this.altura = altura;
	}

}
