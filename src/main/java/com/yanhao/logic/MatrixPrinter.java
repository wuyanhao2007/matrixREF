package com.yanhao.logic;

public class MatrixPrinter {

    public static String toString(double[][] doubles){
        StringBuilder sb = new StringBuilder();
        
        for (double[] row : doubles){
            for (double num : row){
                sb.append(String.format("%8.4f", num));
            }
            sb.append("\n");
        }
        return sb.toString();

    }

}
