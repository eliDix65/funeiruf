
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author elise
 */
public class ElevarCuadrado {
    public static void main(String[] args){

        double numero =Double.parseDouble(JOptionPane.showInputDialog("Ingresa el numero"));
        
        if(numero > 100 ){
            JOptionPane.showMessageDialog(null, "Como el numero ingresado es mayor a 100 pasa a ser 1");
        
        }else if (numero >=0 && numero <= 100){
            numero = Math.pow(numero, 2);
            JOptionPane.showMessageDialog(null, "El numero esta entre 0 y 100 entonces se elava al cuadrado " +numero);
        }
        if (numero < 0){
            numero = Math.pow(numero, 3);
            JOptionPane.showMessageDialog(null, "El numero es menor a 0 entonce s eleva al cubo " +numero);
            
        }
        }
        }
    
        

