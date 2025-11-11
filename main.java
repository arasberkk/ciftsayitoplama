import java.util.Scanner;

public class tek_sayi_toplama {
    public static void main(String[] args) {
        int a;
        int total = 0;
        Scanner input = new Scanner(System.in);

        do{
            System.out.print("sayı giriniz : ");
            a = input.nextInt();
            if(a % 2 == 0 && a % 4 == 0 );
            total += a ;

        }while(a > 0);
        System.out.println("toplam : "+ total);
        
    }
}
