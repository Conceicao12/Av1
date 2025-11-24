/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.conceicao;

/**
 *
 * @author Daten
 */
import javax.swing.JOptionPane;
public class Conceicao {

    public static void main(String[] args) {
        double[] notas = new double[8];
        for(int i=0;i<8;i++){
            String input=JOptionPane.showInputDialog("Digite a nota"+(i+1)+":");
            notas[i]=Double.parseDouble(input);
        }
        double bimestre1=(notas[0]+notas[1])/2;
        double bimestre2=(notas[2]+notas[3])/2;
        double bimestre3=(notas[4]+notas[5])/2;
        double bimestre4=(notas[6]+notas[7])/2;
        double semestre1=(bimestre1+bimestre2)/2;
        double semestre2=(bimestre3+bimestre4)/2;
        double mediaFinal=(semestre1+semestre2)/2;
        StringBuilder resultado=new StringBuilder();
        resultado.append("Praticas\n\n");
        resultado.append(String.format("1oBimestre:%.1f\n",bimestre1));
        resultado.append(String.format("2o Bimestre:%.1f\n",bimestre2));
        resultado.append(String.format("1o Semestre:%.1f\n",semestre1));
        resultado.append("------------------\n");
        resultado.append(String.format("3o Bimestre:%.1f\n",bimestre3));
        resultado.append(String.format("4o Bimestre:%.1f\n",bimestre4));
        resultado.append(String.format("2o Semestre:%.1f\n",semestre2));
        resultado.append("------------------\n");
        resultado.append(String.format("Media Final:%.1f\n",mediaFinal));
        
        
          JOptionPane.showMessageDialog(null,resultado.toString(),"Resultado Final",
        JOptionPane.INFORMATION_MESSAGE);
    
        
        
        
      
       
            
            
        }
    }
       
