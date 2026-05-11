import java.util.Scanner;

public class at_1 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite os numeros da lista");
        int soma=0;
        int[] vert=new int[10];
        for (int i=0;i<10;i++){
            vert[i]=sc.nextInt();
            soma=vert[i]+soma;

        }
        System.out.println("conteudo da lista");
        for (int each :vert){
            System.out.println(each);
        }
        System.out.println(" soma total: " +soma);
        sc.close();
    }
}
