import java.util.Scanner;
public class IVA {

    //Hector Eloy, este programa te calcula el iba de 3 productos y el total a pagar

    public static void main(String [] args) {
            Scanner Sc=new Scanner (System.in);
//definicion de variables y constantes
        final Double IVA = 0.16 ;
            Double resultado;
            Double total;
//ingreso de datos
            System.out.println("ingresar el precio 1 del producto");
        Double precio1 = Sc.nextDouble();

         System.out.println("ingresar el precio 2 del producto");
        Double precio2 = Sc.nextDouble();

        System.out.println("ingresar el precio 3 del producto");
        Double precio3 = Sc.nextDouble();

        total = IVA * (precio1 + precio2 + precio3);
        resultado = precio1 + precio2 + precio3 + total ;
//salida de datos
       System.out.println("el resultado es: " + resultado);
        System.out.println("el total es: " + total);

        
    }
}