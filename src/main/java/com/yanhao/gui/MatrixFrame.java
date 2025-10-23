package com.yanhao.gui;

import com.yanhao.logic.MatrixREF;
import com.yanhao.logic.MatrixRREF;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MatrixFrame extends JFrame {

    private JTextField rowsField, colsField;
    private JPanel matrixPanel;
    private JTextArea outputArea;
    private JTextField[][] cells;

    public MatrixFrame(){

        setTitle("REF");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 900);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10,10));

        JPanel top = new JPanel();
        top.add(new JLabel("row:"));
        rowsField = new JTextField("3", 3);
        top.add(rowsField);
        top.add(new JLabel("column"));
        colsField = new JTextField("4", 4);
        top.add(colsField);
        JButton generateBut = new JButton("generate matrix");
        top.add(generateBut);
        JButton refImplement = new JButton("REF");
        top.add(refImplement);
        JButton rrefImplement = new JButton("RREF");
        top.add(rrefImplement);

        add(top, BorderLayout.NORTH);

        matrixPanel = new JPanel();
        add(new JScrollPane(matrixPanel), BorderLayout.CENTER);

        outputArea = new JTextArea(25, 30);
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.EAST);

        generateBut.addActionListener(e -> generateMatrix());
        refImplement.addActionListener(e -> calculateREF());
        rrefImplement.addActionListener(e -> calculateRREF());
    }

    private void generateMatrix(){

        int r = Integer.parseInt(rowsField.getText());
        int c = Integer.parseInt(colsField.getText());

        matrixPanel.removeAll();
        matrixPanel.setLayout(new GridLayout(r,c,5,5));

        cells = new JTextField[r][c];
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                cells[i][j] = new JTextField("0");
                matrixPanel.add(cells[i][j]);
            }
        }

        matrixPanel.revalidate();
        matrixPanel.repaint();
    }

    private double[][] getMatrix(){
        int r = Integer.parseInt(rowsField.getText());
        int c = Integer.parseInt(colsField.getText());
        double[][] entries = new double[r][c];

        for(int i = 0; i < r; i++){
            for(int j = 0; j < r; j++){
                entries[i][j] = Double.parseDouble(cells[i][j].getText());
            }
        }
        return entries;
    }


    private void calculateRREF(){

        try{
            double[][] entries= getMatrix();
            List<String> steps = MatrixRREF.reduceToRREF(entries);
            outputArea.setText("");
            for (String s : steps){
                outputArea.append(s + "\n");
            }
        } catch (NumberFormatException e){
            JOptionPane.showMessageDialog(this, "is invalid number");
        }


    }

    private void calculateREF(){

        try{
            double[][] entries = getMatrix();
            List<String> steps = MatrixREF.reduceToREF(entries);
            outputArea.setText("");
            for(String s : steps){
                outputArea.append(s + "\n");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "is invalid number");
        }

    }

}

