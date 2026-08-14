package faculdade;

public class Faculdade {
	private String nome;
	private String curso;
	private int RA;
	private double mensalidade;
	private double nota;
	public double getNota() {
		return nota;
	}
	public void setNota(double nota) {
		this.nota = nota;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCurso() {
		return curso;
	}
	public void setCurso(String curso) {
		this.curso = curso;
	}
	public int getRA() {
		return RA;
	}
	public void setRA(int rA) {
		RA = rA;
	}
	public double getMensalidade() {
		return mensalidade;
	}
	public void setMensalidade(double mensalidade) {
		this.mensalidade = mensalidade;
	}
	
	public void calculaNota() {
		if (this.nota >= 9) {
			this.mensalidade = this.mensalidade * 0.50;
		}
	}
}
