import java.util.Scanner;
public class Calculadora {
    public static void main(String[] args) {
        int n1,n2;
        Scanner leer =new Scanner(System.in);
        System.out.println("valor de n1");
        n1=leer.nextInt();
        System.out.println("valor de n2");
        n2=leer.nextInt();
        System.out.println("suma ="+n1+n2);
        System.out.println("multiplicacion ="+n1*n2);
        System.out.println("division ="+n1/n2);
        leer.close();
    }
    
}