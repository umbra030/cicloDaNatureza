package control;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import model.Presa;
import model.Predador;

public class Simulacao {

	private int tamanho = 20;
	private int a = 10;
	private int b = 5;
	private List<Presa> presas = new ArrayList<>();
	private List<Predador> predadores = new ArrayList<>();
	
	public Simulacao() {
		
		for(int i = 0; i < a; i++) {
			presas.add(new Presa((int)(Math.random() * tamanho), (int)(Math.random() * tamanho)));
		}
		
		for(int i = 0; i < b; i++) {
			predadores.add(new Predador((int)(Math.random() * tamanho), (int)(Math.random() * tamanho), 10));
		}
		
	}
	
	public void start(int turnos) {
		
		for(int i = 0; i < turnos; i++) {
			
			//presas
			List<Presa> presinhas = new ArrayList<>();
			for(Presa p : presas) {
				p.mover(tamanho);
				if(p.reproduz()) presinhas.add(p.nasce());
			}
			presas.addAll(presinhas);
			
			//predadores
			Iterator<Predador> it = predadores.iterator();
			while(it.hasNext()) {
				Predador p = it.next();
				p.mover(tamanho);
				
				Iterator<Presa> ip = presas.iterator();
				while(ip.hasNext()) {
					Presa pr = ip.next();
					if(pr.getX() == p.getX() && pr.getY() == pr.getY()) {
						ip.remove();
						p.comeu();
						break;
					}
				}
				
				if(!p.vivo()) it.remove();
				
			}
			
			System.out.println("Turno: " + i + "  Presas: " + presas.size() + "  Predadores: " + predadores.size());
			System.out.println();
			if(presas.isEmpty() || predadores.isEmpty()) break;
			
		}
		
	}

}
