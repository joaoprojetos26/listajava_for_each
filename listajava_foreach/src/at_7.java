import java.util.Scanner;

public class at_7 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("por favor digite 10 numeros inteiros ");
        int soma=0;
        int cont=0;
        int[] vert= new int[10];
        for (int i=0;i<10;i++){
            vert[i]=sc.nextInt();
        }
        for (int each:vert){
            soma=each+soma;
        }
        System.out.println("a media dos valores" +soma/10);
        for (int each:vert){
            if (each>(soma/10)){
                cont++;
            }
        }
        System.out.println("a quantidade de numeros acima da media  " +cont);
        sc.close();
    }
}
