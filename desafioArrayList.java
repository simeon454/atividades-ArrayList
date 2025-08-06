package projetosJava;
import java.util.Scanner;
import java.util.ArrayList;
public class desafioArrayList {

	public static void main(String[] args) {
		
		        ArrayList<Integer> numeros = new ArrayList<>();
		        Scanner ler = new Scanner(System.in);
		        
		        System.out.println("digite numeros inteiros (digite 0 para encerrar):");
		        
		        int numero;
		        do {
		            System.out.print("numero: ");
		            numero = ler.nextInt();
		            if (numero != 0) {
		                numeros.add(numero);
		            }
		        } while (numero != 0);

		        int soma = 0;
		        for (int i = 0; i < numeros.size(); i++) {
		            soma += numeros.get(i);
		        }

		        System.out.println("soma dos numeros: " + soma);

		        ler.close();
		    }
		}


