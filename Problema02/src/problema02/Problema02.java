/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema02;

/**
 *
 * @author SALASC
 */
public class Problema02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String informe = "";
        double fahrenheit = 20;
        double celsius;

        for (int i = 0; i <= 20; i++) {
            celsius = (5.0 / 9) * (fahrenheit - 32);
            informe = String.format("%sOperación(%d) Fahrenheit: %.2f "
                    + "===> Celcius: %.2f\n",
                    informe, i, fahrenheit, celsius);
            fahrenheit += 4;
        }

        System.out.printf("%s", informe);
    }
    
}
