/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema03;

/**
 *
 * @author SALASC
 */
public class Problema03 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String informe = "";

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                informe = String.format("%s*", informe);
            }
            informe = String.format("%s\n", informe);
        }

        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                informe = String.format("%s*", informe);
            }
            informe = String.format("%s\n", informe);
        }

        System.out.printf("%s", informe); 
    }
    
}
