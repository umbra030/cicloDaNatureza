package model;

public class Predador extends Base{

	public Predador(int x, int y, int saciedade){
		super(x, y, saciedade);
	}
	
	public void mover(int tamanho) {
		x = (x +(int)(Math.random() * 3) - 1 + tamanho) % tamanho;
		y = (y +(int)(Math.random() * 3) - 1 + tamanho) % tamanho;
		saciedade--;
	}
	
	public boolean vivo() {
		return saciedade > 0;
	}
	
	public int comeu() {
		return saciedade += 5;
	}
	
}
