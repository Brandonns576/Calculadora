package org.example;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculadora extends JFrame {
    private JPanel calculadora;
    private JTextField numero1Field;
    private JTextField numero2Field;
    private JLabel numero1Label;
    private JLabel numero2Label;
    private JButton sumaButton;
    private JLabel totalLabel;
    private JLabel montoLabel;
    private JButton Restabutton;
    private JButton Multiplicacionbutton;
    private JButton Divisionbutton;
    private JButton Clearbutton;

    public Calculadora() {

        setContentPane(calculadora);
        setTitle("Calculadora");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 400);
        setLocationRelativeTo(null);
        setVisible(true);

        sumaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int numero1 = Integer.parseInt(numero1Field.getText());
                    int numero2 = Integer.parseInt(numero2Field.getText());


                    int total = numero1 + numero2;
                    montoLabel.setText(String.valueOf(total));
                }catch (NumberFormatException exception){
                    JOptionPane.showMessageDialog(null,"solo se aceptn numeros");
                }catch (Exception ex){
                JOptionPane.showMessageDialog(null, "upss ocurrio un error intentalo de nuevo");
                }
                }
        });
        Restabutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int numero1 = Integer.parseInt(numero1Field.getText());
                    int numero2 = Integer.parseInt(numero2Field.getText());


                    int total = numero1 - numero2;
                    montoLabel.setText(String.valueOf(total));
                }catch (NumberFormatException exception){
                    JOptionPane.showMessageDialog(null,"solo se aceptn numeros");
                }catch (Exception ex){
                    JOptionPane.showMessageDialog(null, "upss ocurrio un error intentalo de nuevo");
                }
            }

        });
        Multiplicacionbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int numero1 = Integer.parseInt(numero1Field.getText());
                    int numero2 = Integer.parseInt(numero2Field.getText());
                    int total = numero1 * numero2;
                    montoLabel.setText(String.valueOf(total));
                }catch (NumberFormatException exception){
                    JOptionPane.showMessageDialog(null,"solo se aceptn numeros");
                }catch (Exception ex){
                    JOptionPane.showMessageDialog(null, "upss ocurrio un error intentalo de nuevo");
                }
            }

        });
        Divisionbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int numero1 = Integer.parseInt(numero1Field.getText());
                    int numero2 = Integer.parseInt(numero2Field.getText());
                    int total = numero1 / numero2;
                    montoLabel.setText(String.valueOf(total));
                }catch (NumberFormatException exception){
                    JOptionPane.showMessageDialog(null,"solo se aceptn numeros");
                }catch (Exception ex){
                    JOptionPane.showMessageDialog(null, "upss ocurrio un error intentalo de nuevo");
                }
            }

        });
        Clearbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    numero1Field.setText(String.valueOf(""));
                    numero2Field.setText(String.valueOf(""));
                    montoLabel.setText(String.valueOf(""));
                }catch (Exception ex){
                    JOptionPane.showMessageDialog(null,"error");
                }
            }
        });
    }

}
