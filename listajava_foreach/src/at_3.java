import java.util.Scanner;

public class at_3 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("por favor digite 15 numeros e vamos dizer qual numero e par ");
        int[] verts = new int[15];
        for (int i = 0; i < 15; i++) {
            verts[i] = sc.nextInt();
            System.out.println("digite novamente");
        }
        for (int each:verts){
            if (each%2==0){
                System.out.println("os numeros pares sao:" +each);
            }
        }
        sc.close();
    }
}

