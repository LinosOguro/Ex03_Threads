package controller;

public class ThreadController extends Thread {

	private int n;
	private int[] vet;

	public ThreadController(int n, int[] vet) {
		this.n = n;
		this.vet = vet;
	}
	
	
	@SuppressWarnings("unused")
	public void run() {
		double tInicial = System.nanoTime();

		if (n % 2 == 0) {
			for (int i = 0; i < vet.length; i++) {
				int valor = vet[i];
			}
			
			double tFinal = System.nanoTime();
			double s = (tFinal - tInicial) / 1_000_000_000.0;
			System.out.println("Tempo PAR: " + s + "s");
		} else {
			for (int valor : vet) {
				int v = valor;
			}
			double tFinal = System.nanoTime();
			double s = (tFinal - tInicial) / 1_000_000_000.0;
			System.out.println("Tempo IMPAR: " + s + "s");
		}
	}
}
