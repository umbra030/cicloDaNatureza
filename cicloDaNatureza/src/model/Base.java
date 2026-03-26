package model;

public abstract class Base {
	
	protected int x;
	protected int y;
	protected int saciedade;
	
	public Base(int x, int y, int saciedade){
		this.x = x;
		this.y = y;
		this.saciedade = saciedade;
	}
	
	public abstract void mover(int tamanho);

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getSaciedade() {
		return saciedade;
	}

	public void setSaciedade(int saciedade) {
		this.saciedade = saciedade;
	}
	
}
