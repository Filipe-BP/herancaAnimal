package poo;

public class Cachorro extends Animal{
	
	public Cachorro() {
		this.multiplicador = 1.5;
	}
	
	
	
	@Override
	public String toString() {
		return "O cachorro " + this.getNome()+" caminhou " + this.getDistancia() + " metros e late";
	}
}
