import java.util.Scanner;
public class IVA {

    public static void main(String [] args) {
            Scanner Sc=new Scanner (System.in);

        final Double IVA = 0.16 ;
            Double resultado;
            Double total;

            System.out.println("ingresar el precio 1 del producto");
        Double precio1 = Sc.nextDouble();

         System.out.println("ingresar el precio 2 del producto");
        Double precio2 = Sc.nextDouble();

        System.out.println("ingresar el precio 3 del producto");
        Double precio3 = Sc.nextDouble();

        total = IVA * (precio1 + precio2 + precio3);
        resultado = precio1 + precio2 + precio3 + total ;

       System.out.println("el iva es: " + resultado);
        System.out.println("el resltado es: " + total);
        
    }
}