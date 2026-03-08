import java.util.Scanner;

/*1. Implemente um programa que recebe repetidamente um número de 1 a 12, enquanto
esse número for diferente de 0 (zero), e imprime o mês correspondente. Quando o
número estiver fora do intervalo permitido, a mensagem “mês inválido” deverá ser
exibida.*/

public class Main{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número de 1 a 12:");
        int numero = sc.nextInt();

        do {
            switch (numero) {
                case 1:
                    System.out.println("Janeiro");
                    break;
                case 2:
                    System.out.println("Fevereiro");
                    break;
                case 3:
                    System.out.println("Março");
                    break;
                case 4:
                    System.out.println("Abril");
                    break;
                case 5:
                    System.out.println("Maio");
                    break;
                case 6:
                    System.out.println("Junho");
                    break;
                case 7:
                    System.out.println("Julho");
                    break;
                case 8:
                    System.out.println("Agosto");
                    break;
                case 9:
                    System.out.println("Setembro");
                    break;
                case 10:
                    System.out.println("Outubro");
                    break;
                case 11:
                    System.out.println("Novembro");
                    break;
                case 12:
                    System.out.println("Dezembro");
                    break;
                default:
                    System.out.println("Mês inválido");
                }

            if (numero > 12){
                System.out.println("Mês inválido");
                System.out.println("Digite um número de 1 a 12: \n(0 para sair)");
                numero = sc.nextInt();
            }
            
       } while (numero != 0);       
    }
}