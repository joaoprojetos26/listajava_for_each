import java.util.Scanner;

public class at_2 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite 5 nomes de cidade");
        String[] vert=new String[5];
        for (int i=0;i<5;i++) {
            vert[i] = sc.next();
        }
        System.out.println("lista de cidade");
        for (String each:vert){
            System.out.println(each);
        }
        sc.close();
    }
}
