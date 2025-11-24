/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.concecao1;

/**
 *
 * @author Daten
 */
import javax.swing.JOptionPane;
public class Concecao1 {

    public static void main(String[] args) {

// Entrada da temperatura em Celsius
 String input=JOptionPane.showInputDialog("Digite a temperatura em Celsius(°C):");
 double celsius=Double.parseDouble(input);
 

// Conversoes
double fahrenheit=(celsius*9/5)+32;
double kelvin = celsius + 273.15; 


//Montagem da menssagem de saida
StringBuilder resultado=new StringBuilder();
resultado.append("Praticas\n\n");
resultado.append(String.format("Temperatura em Celsius:%.2f°c\n",celsius));
resultado.append(String.format("Temperatura em fahrenheit:%.2f°F\n",fahrenheit));
resultado.append(String.format("Temperatura em kelvin:%.2fK",kelvin));


// Exibicao do resultado
 JOptionPane.showMessageDialog(null,resultado.toString(),"Conversao de Temperatura",
   JOptionPane.INFORMATION_MESSAGE); 
    }
}
