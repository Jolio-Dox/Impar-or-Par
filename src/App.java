

import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int num = sc.nextInt();
        if (num % 2 != 0){
            System.out.println("O numero é ímpar.");
        }
        if (num % 2 == 0){
            if (num >= 2 && num <= 5){
                System.out.println("A");
            }
            else if (num >= 6 && num <= 20){
                System.out.println("B");
            }
            else if (num > 20){
                System.out.println("C");
            }
        }
        sc.close();
    }
}
