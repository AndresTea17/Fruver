import java.util.Scanner;

public class Fruver {

    public static void main(String[] args) {
        final double PRECIO_MANZANA = 1000;
        final double PRECIO_BANANO = 800;
        Scanner entrada = new Scanner(System.in); 

        double banano, manzana;

        System.out.println("Cantidad de manzana que desea comprar: ");
        manzana = entrada.nextDouble();

        System.out.println("Cantidad de banano que desea comprar: ");
        banano = entrada.nextDouble();

        double subtotal_manzana, subtotal_banano, sumar_subtotales, descuento, total_final; 
        subtotal_manzana = subtotal_manzana(manzana, PRECIO_MANZANA);
        subtotal_banano = subtotal_banano(banano, PRECIO_BANANO);
        sumar_subtotales = sumar_subtotales(subtotal_manzana, subtotal_banano);
        descuento = descuento(sumar_subtotales, 0.1);
        total_final = total_final(sumar_subtotales, descuento);

        System.out.println("El subtotal de las manzanas es: " + subtotal_manzana);
        System.out.println("El subtotal de los bananos es: " + subtotal_banano);
        System.out.println("La suma de los subtotales es: " + sumar_subtotales);
        System.out.println("El descuento es: " + descuento);
        System.out.println("El total a pagar sería: " + total_final);

    }

    public static double subtotal_manzana(double manzana, double precio) {
        double subtotal_manzana = manzana * precio;
        return subtotal_manzana;
    }

    public static double subtotal_banano(double banano, double PRECIO) {
        return banano * PRECIO;
    }

    public static double sumar_subtotales(double manzanat, double bananot) {
        return manzanat + bananot;
    }

    public static double descuento(double totalsub, double des) {
        return totalsub * des;
    }

    public static double total_final(double totalsub, double pdes) {
        return totalsub - pdes;
    }

}