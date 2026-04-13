
package generarsecuenciadecuadros;
import java.util.Scanner;

public class Generarsecuenciadecuadros {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         
         System.out.print("Ingrese un numero entero positivo: ");
         int limite = sc.nextInt();
         
         int i = 1;
         
         System.out.print("Cuadrados desde 1 hasta " + limite + ":");
         
         do{
             int cuadrado = i* i;
             System.out.println(i + " ^ 2 = " + cuadrado);
             i++;
         }while (i <= limite);
         sc.close();
    }
    
}
