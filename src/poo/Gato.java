package poo;

public class Gato extends Animal{
	
	public Gato() {
        this.multiplicador = 1.0; 
    }

    
	
	@Override
	public String toString() {
		return "O gato " + this.getNome()+" caminhou " + this.getDistancia() + " e mia";
	}
}
