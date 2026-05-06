import java.util.Scanner;

public class Ex07 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Qual Tabuada você quer saber?");
        int x = sc.nextInt();

        for (int i =1;i<=10;i++){
            System.out.println(x+"x"+i+"="+(i*x));
        }
    }
}
