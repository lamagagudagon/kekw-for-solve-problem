import java.util.Scanner;
public class pyramid4 {
    public static void main(String[] args) {
        Scanner kb=new Scanner(System.in);
        int num1=kb.nextInt();
        for(int i=1;i<=num1;i++){
            for(int j=num1;j>i;j--){
                System.out.print(" ");
            }
            for(int j2=1;j2<i*2-1;j2++){
                System.out.print("*");
            }
            System.out.println();
        }

        for(int i=1;i<num1;i++){
            for(int j=1;j<=i;j++){
                System.out.print(" ");
            }
            for(int j2=num1*2-3;j2>=i*2-1;j2--){
                System.out.print("*");
            }
            System.out.println();
        }
        kb.close();
    }
}
