import java.util.Scanner;

public class Eleicao {
    static void main() throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        int Lula = 0, Bolsonaro = 0;

        System.out.println("Quantas pessoas vao votar? (-1 para sair)");
        int quantidade = sc.nextInt();

        for (int i=1;i<=quantidade;i++){

            System.out.println("Em quem deseja Votar?\n"+"1 - Lula\n"+"2 - Bolsonaro");
            int a = sc.nextInt();
            switch (a){
                case 1:
                    Lula++;
                    System.out.println(quantidade+" de pessoas votaram no Lula\n");
                    break;
                case 2:
                    Bolsonaro++;
                    System.out.println(quantidade+" de pessoas votaram no Bolsonaro\n");
                    break;
                default:
                    System.out.println("Digite um valor valido\n");
                    break;
            }
        }

        System.out.println("---------- Tabela de Votos ----------\n"+
                "Lula = "+Lula+"\n"+
                "Bolsonaro = "+Bolsonaro);

        if (Bolsonaro>Lula){
            System.out.println("Bolsonaro Venceu!");
        }else if (Lula>Bolsonaro){
            System.out.println("Lula Venceu");
        }else {
            System.out.println("Impate");
        }
    }
}
