package model;

public class Presa extends Base{
	
	private int r = 0;
	
	public Presa(int x, int y){
		super(x, y, 0);
	}
	
	public void mover(int tamanho) {
		x = (x +(int)(Math.random() * 3) - 1 + tamanho) % tamanho;
		y = (y +(int)(Math.random() * 3) - 1 + tamanho) % tamanho;
		r++;
	}
	
	public boolean reproduz(){
		return r >= 10;
	}
	
	public Presa nasce() {
		r = 0;
		return new Presa(x, y);
	}

}
