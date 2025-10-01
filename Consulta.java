package construtor;

public class Consulta {
	private String NomeDentista;
	private String NomePaciente;
	private String data;

	public Consulta(String data, String NomePaciente) {
		this.data = data;
	}

	public Consulta(String NomeDentista, String NomePaciente, String data) {
		this.NomePaciente = NomePaciente;
	}

	public Consulta(String NomeDentista) {
		this.NomeDentista = NomeDentista;
	}

	public String getNomeDentista() {
		return NomeDentista;
	}

	public void setNomeDentista(String NomeDentista) {
		this.NomeDentista = NomeDentista;
	}

	public String getNomePaciente() {
		return NomePaciente;
	}

	public void setNomePaciente(String NomePaciente) {
		this.NomePaciente = NomePaciente;
	}

	public String getdata() {
		return data;
	}

	public void setdata(String data) {
		this.data = data;
	}

}
