//Victor Lima Silva
//Feito em: 21/08/2025
package calculadora_simples;

import javax.swing.*;
import java.awt.event.*;

public class calculadora {

	public static void main(String[] args) {
		JFrame painel = new JFrame();
		painel.setSize(1000, 800);
		painel.setVisible(true);
		
		JTextField campoNumber_01 = new JTextField();
		JTextField campoNumber_02 = new JTextField();
		campoNumber_01.setVisible(true);
		campoNumber_01.setBounds(200, 250, 160, 30);
		campoNumber_02.setVisible(true);
		campoNumber_02.setBounds(400, 250, 160, 30);
		
		JButton btnSoma = new JButton("SOMAR");
		btnSoma.setVisible(true);
		btnSoma.setBounds(600, 250, 160, 30);
		
		JButton btnSub = new JButton("SUBTRAÇÃO");
		btnSub.setVisible(true);
		btnSub.setBounds(600, 280, 160, 30);
		
		JButton btnMult = new JButton("MULTIPLICAÇÃO");
		btnMult.setVisible(true);
		btnMult.setBounds(600, 310, 160, 30);
		
		JButton btnDiv = new JButton("DIVISÃO");
		btnDiv.setVisible(true);
		btnDiv.setBounds(600, 340, 160, 30);
		
		JLabel resultado = new JLabel("0");
		resultado.setBounds(500, 250, 160, 30);
		
		painel.add(campoNumber_01);
		painel.add(campoNumber_02);
		painel.add(btnSoma);
		painel.add(btnSub);
		painel.add(btnMult);
		painel.add(btnDiv);
		painel.add(resultado);
		
		btnSoma.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				double number01 = Double.parseDouble(campoNumber_01.getText());
				double number02 = Double.parseDouble(campoNumber_02.getText());
				
				
				double resultado_operacao = number01 + number02;
				resultado.setText("Resultado: " + resultado_operacao);
			}
		});
		btnSub.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				double number01 = Double.parseDouble(campoNumber_01.getText());
				double number02 = Double.parseDouble(campoNumber_02.getText());
				
				
				double resultado_operacao = number01 - number02;
				resultado.setText("Resultado: " + resultado_operacao);
			}
		});
		btnMult.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				double number01 = Double.parseDouble(campoNumber_01.getText());
				double number02 = Double.parseDouble(campoNumber_02.getText());
				
				
				double resultado_operacao = number01 * number02;
				resultado.setText("Resultado: " + resultado_operacao);
			}
		});
		btnDiv.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				double number01 = Double.parseDouble(campoNumber_01.getText());
				double number02 = Double.parseDouble(campoNumber_02.getText());
				
				
				double resultado_operacao = number01 / number02;
				resultado.setText("Resultado: " + resultado_operacao);
			}
		});
	}

}
