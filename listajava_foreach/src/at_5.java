import java.util.Scanner;

public class at_5 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite de 1 a 10 por favor");
        int soma=0;
        int [] vert= new int[10];
        for (int i=0;i<10;i++){
            vert[i]=sc.nextInt();
        }
        for (int each:vert){
            soma=each*5;
            System.out.println("a tabuada de 5 e:" +soma);
        }
             sc.close();
    }
}
