import java.util.Scanner;

public class projetoEstruturaReteticao {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu nome");
        String nome = sc.nextLine();

        metodoIteracao();

        int quantidadeLetras = nome.length();

        System.out.println("O nome "+nome+" tem "+quantidadeLetras+" letras. ");

        System.out.println("Repetição do nome: ");
        for (int i = 0; i < quantidadeLetras; i++){
            System.out.println(nome);
        }



    }


    public static void metodoIteracao(){
        System.out.println("Digite um número positivo:");

        Scanner sc = new Scanner(System.in);

        int numero = sc.nextInt();


        while (true) {

            if(numero > 0) {
                System.out.println("Método crescente: ");
                for (int i = 0; i <= numero; i++) {
                    System.out.println(i);
                }
                System.out.println("Método decrescente: ");
                for (int i = numero; i >= 0; i--) {
                    System.out.println(i);
                }
                break;
            }

        }

    }
}
