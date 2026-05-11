import java.util.Scanner;

public class at_4 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite 8 notas");
        double[] vert=new double[8];
        for (int i=0;i<8;i++){
            vert[i]=sc.nextDouble();
            System.out.println("digite novamente");
        }
        for (double each:vert){
            if (each<5.0){
                System.out.println(each+"ALERTA NOTA BAIXA");
            } else if (each>=5.0) {
                System.out.println(each);
            }

        }
    }
}
