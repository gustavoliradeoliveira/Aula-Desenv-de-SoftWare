import java.util.Scanner;
public class pedidonum{

    public static void main(String args[]){
        Scanner entrada = new Scanner(System.in);

        int numero = 0;

        while(numero != 1234){
            System.out.println("Digite Sua Senha: ");
            numero = entrada.nextInt();
        }

        System.out.print("Sua Senha é: " + "****");
        };
    };