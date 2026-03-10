import java.util.Scanner;
public class pedidonum{

    public static void main(String args[]){
        Scanner entrada = new Scanner(System.in);

        int numero = 1;
        int soma = 0;

        while(numero != 0){
            System.out.println("Digite um Número (0 para sair).");
            numero = entrada.nextInt();
            soma = soma + numero;
        }

        System.out.print("programa Finalizado");
        };
    };
