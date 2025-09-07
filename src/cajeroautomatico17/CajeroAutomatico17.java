/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cajeroautomatico17;
/**
 * @author juanse
 * Fecha de creación: domingo 07 de septiembre de 2025
 * Requerimiento: Saldo inicial de $1.000.000. 
 * Con while, pide montos de retiro hasta que el usuario digite 0 o el saldo se agote.
 * No permitir retiros mayores al saldo. Al final, muestra saldo restante.
 */
import javax.swing.JOptionPane;
public class CajeroAutomatico17 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO
        int saldoInicial = 1000000;
        while (saldoInicial>0 ) {
            int montoRetiro = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el monto de retiro"));
            if (montoRetiro<=saldoInicial) {
                saldoInicial -= montoRetiro;
                if (saldoInicial==0) {
                    JOptionPane.showMessageDialog(null, "Retiro exitoso, \n Saldo: " + saldoInicial);
                    break;
                } else if (montoRetiro==0) {
                    JOptionPane.showMessageDialog(null, "Fin del programa \n Saldo: " + saldoInicial);
                    break;
                } else {
                    JOptionPane.showMessageDialog(null, "Retiro exitoso, \n Saldo: " + saldoInicial);
                }
            } else {
                JOptionPane.showMessageDialog(null, "Retiro no permitido, \n ya que es mayor al saldo. \n saldo: " + saldoInicial);
            }
        }
    } 
}