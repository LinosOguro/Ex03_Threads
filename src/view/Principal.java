package view;

import java.util.*;
import controller.ThreadController;

public class Principal {

	public static void main(String[] args) {
		int[] vet = new int[1000];
		Random rd = new Random();
		
		for (int i = 0; i < vet.length; i++) {
			vet[i] = rd.nextInt(100);
		}
		
		ThreadController t1 = new ThreadController(1, vet);
		ThreadController t2 = new ThreadController(2, vet);
		
		t1.start();
		t2.start();
	}

}
