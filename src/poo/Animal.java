package poo;

public class Animal {
	private String nome;
	private String raca;
	private double distancia;
	protected double multiplicador;
	
	public Animal() {
		
	}
	
	public Animal(String nome, String raca, double distancia, double multiplicador) {
		this.nome=nome;
		this.raca=raca;
		this.distancia=distancia;
		this.multiplicador = multiplicador;
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome=nome;
	}
	
	public String getRaca() {
		return raca;
	}
	
	public void setRaca(String raca) {
		this.raca=raca;
	}
	
	public double getDistancia() {
		return distancia;
	}
	
	public void setDistancia(double distancia) {
		this.distancia=distancia*multiplicador;
	}
	
	public String toString() {
		return "O "+ this.getNome()+" caminha";
	}
	
}
