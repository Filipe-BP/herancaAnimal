package poo;

public class Principal {
	
	public static void main(String[] args) {
		
		Cachorro c = new Cachorro();
		
		Gato g = new Gato();
		
		c.setNome("toto");
		c.setRaca("vira-lata");
		c.setDistancia(10);
		
		g.setNome("floquinho");
		g.setRaca("siames");
		g.setDistancia(10);
		
		System.out.println(c);
		System.out.println(g);
	}
	
}
