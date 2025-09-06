package teatromoro2;

import java.util.Scanner;
import java.text.NumberFormat;
import java.util.Locale;

public class TeatroMoro2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        final double IVA_RATE = 0.19; 

        boolean[] zonaA = new boolean[10];
        boolean[] zonaB = new boolean[10];
        boolean[] zonaC = new boolean[10];

        boolean salir = false;

        System.out.println("Bienvenido al Sistema de Venta de Entradas del Teatro Moro");

        while (!salir) {
            System.out.println("\nSeleccione una opcion: ");
            System.out.println("1. Comprar entrada");
            System.out.println("2. Salir");
            String opcion = sc.nextLine().trim();

            if (opcion.equals("1")) {
                boolean otraCompra = true;
                while (otraCompra) {
                    System.out.println("\nZonas disponibles:");
                    System.out.println("A - $20.000");
                    System.out.println("B - $15.000");
                    System.out.println("C - $10.000");
                    System.out.print("Ingrese la zona (A, B o C): ");
                    String zona = sc.nextLine().toUpperCase();

                    boolean[] zonaElegida;
                    int precioBase;
                    switch (zona) {
                        case "A":
                            zonaElegida = zonaA;
                            precioBase = 20000;
                            break;
                        case "B":
                            zonaElegida = zonaB;
                            precioBase = 15000;
                            break;
                        case "C":
                            zonaElegida = zonaC;
                            precioBase = 10000;
                            break;
                        default:
                            System.out.println("Zona invalida. Intente nuevamente.\n");
                            continue;
                    }

                    System.out.print("\nAsientos disponibles: ");
                    for (int i = 0; i < zonaElegida.length; i++) {
                        if (!zonaElegida[i]) {
                            System.out.print((i + 1) + " ");
                        }
                    }
                    System.out.println();

                    System.out.print("Seleccione un asiento (1-10): ");
                    int asiento;
                    try {
                        asiento = Integer.parseInt(sc.nextLine());
                        if (asiento < 1 || asiento > 10) {
                            System.out.println("Asiento invalido. Intente nuevamente.\n");
                            continue;
                        }
                        if (zonaElegida[asiento - 1]) {
                            System.out.println("Asiento ocupado. Intente otro.\n");
                            continue;
                        }
                        zonaElegida[asiento - 1] = true; 
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada invalida. Intente nuevamente.\n");
                        continue;
                    }

                    System.out.print("\nIngrese su edad: ");
                    int edad;
                    try {
                        edad = Integer.parseInt(sc.nextLine());
                        if (edad <= 0 || edad > 100) {
                            System.out.println("Edad invalida. Intente nuevamente.\n");
                            continue;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada invalida. Intente nuevamente.\n");
                        continue;
                    }

                    System.out.print("\nEs estudiante? (si/no): ");
                    String esEstudiante = sc.nextLine().trim().toLowerCase();

                    double descuento = 0;
                    if (edad >= 60) {
                        descuento = 0.15;
                    } else if (esEstudiante.equals("si")) {
                        descuento = 0.10;
                    }

                    double precioFinal = precioBase - (precioBase * descuento);
                    double iva = precioFinal * IVA_RATE;
                    double total = precioFinal + iva;

                    NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("es", "CL"));

                    System.out.println("\nRESUMEN DE LA COMPRA");
                    System.out.println("Zona: " + zona);
                    System.out.println("Asiento: " + asiento);
                    System.out.println("Precio base: " + nf.format(precioBase));
                    System.out.println("Descuento aplicado: " + (descuento * 100) + "%");
                    System.out.println("Precio con descuento: " + nf.format(precioFinal));
                    System.out.println("IVA (19%): " + nf.format(iva));
                    System.out.println("Total a pagar: " + nf.format(total));

                    System.out.print("Desea confirmar la compra? (si/no): ");
                    String confirmacion = sc.nextLine().trim().toLowerCase();
                    if (confirmacion.equals("si")) {
                        System.out.println("Compra confirmada. Gracias por su preferencia!\n");
                    } else {
                        zonaElegida[asiento - 1] = false;
                        System.out.println("Compra cancelada.\n");
                    }

                    System.out.print("Desea realizar otra compra? (si/no): ");
                    String resp = sc.nextLine().trim().toLowerCase();
                    if (resp.equals("no")) {
                        otraCompra = false;
                    }
                }

            } else if (opcion.equals("2")) {
                salir = true;
                System.out.println("Gracias por usar el sistema del Teatro Moro. Nos vemos!");
            } else {
                System.out.println("Opcion invalida. Intente nuevamente.\n");
            }
        }

        sc.close();
    }
}
