import java.util.Scanner;

public class Ex10 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int x,z=0; // x é o Input, y é o calc
        double y=0;
        for (int i = 0;i<5;i++){
            System.out.println("me da uma nota ("+i+" restantes)");
            x = sc.nextInt();
            y +=x;
            z++;
        }
        System.out.println(y/z);
    }
}
