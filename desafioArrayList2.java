package projetosJava;
import java.util.Scanner;
import java.util.ArrayList;
public class desafioArrayList2 {

	public static void main(String[] args) {
	
		        ArrayList<Integer> numeros = new ArrayList<>();
		        Scanner ler = new Scanner(System.in);

		        System.out.println("Digite números inteiros (digite 0 para encerrar):");

		        int numero;
		        
		        do {
		            System.out.print("Número: ");
		            numero = ler.nextInt();
		            if (numero != 0) {
		                numeros.add(numero);
		            }
		        } while (numero != 0);
		        System.out.println("\nNúmeros pares digitados:");
		        for (int i = 0; i < numeros.size(); i++) {
		            if (numeros.get(i) % 2 == 0) {
		                System.out.println(numeros.get(i));
		            }
		        }

		        ler.close();
		    }
		}

