/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema04;
import java.util.Scanner;
import java.util.Locale;
/**
 *
 * @author SALASC
 */
public class Problema04 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        
        String nombre;
        double saldo;
        int opcion;
        int consultas = 0;
        int depositos = 0;
        int retiros = 0;
        double totalDepositado = 0;
        double totalRetirado = 0;
        double valor;
        String informe = "REPORTE DE OPERACIONES BANCARIAS\n\n";

        System.out.println("Ingrese el nombre del cliente:");
        nombre = entrada.nextLine();
        System.out.println("Ingrese el saldo inicial:");
        saldo = entrada.nextDouble();
        

        informe = String.format("%sCliente: %s\n"
                + "Saldo inicial: $%.2f\n\n", informe, nombre, saldo);

        do {
            System.out.printf("\nOPERACIONES BANCARIAS\n\n"
                    + "1. Consultar saldo\n"
                    + "2. Depositar dinero\n"
                    + "3. Retirar dinero\n"
                    + "4. Finalizar operaciones\n\n"
                    + "Seleccione una opción: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.printf(Locale.US,
                            "Saldo disponible: $%.2f\n", saldo);
                    consultas++;
                    break;
                case 2:
                    System.out.println("Cantidad a depositar:");
                    valor = entrada.nextDouble();
                    if (valor > 0) {
                        saldo += valor;
                        totalDepositado += valor;
                        depositos++;
                    } else {
                        System.out.println("Valor no válido");
                    }
                    break;
                case 3:
                    System.out.println("Cantidad a retirar:");
                    valor = entrada.nextDouble();
                    if (valor <= 0) {
                        System.out.println("Valor no válido");
                    } else if (valor > saldo) {
                        System.out.println("Saldo insuficiente");
                    } else {
                        saldo -= valor;
                        totalRetirado += valor;
                        retiros++;
                    }
                    break;
                case 4:
                    System.out.println("Operaciones finalizadas\n");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 4);

        informe = String.format("%sResumen de operaciones:\n\n"
                + "Número de consultas de saldo: %d\n"
                + "Número de depósitos: %d\n"
                + "Número de retiros: %d\n"
                + "Total depositado: $%.2f\n"
                + "Total retirado: $%.2f\n"
                + "Saldo final: $%.2f\n",
                informe, consultas, depositos, retiros,
                totalDepositado, totalRetirado, saldo);

        System.out.printf("%s", informe); 
    }
    
}
