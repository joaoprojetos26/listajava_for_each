import java.util.Scanner;

public class at_6 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite 12 numeros");
        int maior = 0;
        int menor = 0;
        int[] vert = new int[12];
        for (int i = 0; i < 12; i++) {
            vert[i]= sc.nextInt();
            menor=vert[0];
            if (vert[i]>maior) {
                maior=vert[i];
            }
            if (vert[i]<menor){
                menor=vert[i];
            }
        }
        for (int each:vert){
            System.out.println("numeros digitados na lista: "+each);
        }
        System.out.println("maior numero da lista:" + maior);
        System.out.println("menor numero da lista:" + menor);
        sc.close();
    }
}
