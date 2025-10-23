package com.yanhao.logic;

import java.util.ArrayList;
import java.util.List;

public class MatrixREF {

//    public static void main(String[] args) {
//        double[][] A = {
//                {1,2,3},
//                {4,5,6},
//                {7,8,9}
//        };
//        List<String> steps = reduceToREF(A);
//        for(String s : steps){
//            System.out.println(s);
//        }
//    }



    public static double[][] REFLogic(double[][] A){

        int m = A.length;
        int n = A[0].length;
        int row = 0;

        for (int col = 0; col < n && row < m; col++) {
            int pivotRow = -1;
            for (int num = row; num < m; num++) {
                if (Math.abs(A[num][col]) > 1e-9) {
                    pivotRow = num;
                    break;
                }
            }
            if (pivotRow == -1) {
                continue;
            }

            if (pivotRow != row) {
                double[] temp = A[pivotRow];
                A[pivotRow] = A[row];
                A[row] = temp;
            }

            double pivot = A[row][col];
            if (Math.abs(A[row][col] - 1.0) > 1e-9) {
                for (int j = col; j < n; j++) {
                    A[row][j] /= pivot;
                }

            }

            for(int i = row + 1; i < m; i++) {
                double factor = A[i][col];
                if (Math.abs(factor) > 1e-9) {
                    for (int j = col; j < n; j++) {
                        A[i][j] -= factor * A[row][j];
                    }

                }
            }
            row++;
        }

        return A;
    }



    public static List<String> reduceToREF(double[][] A) {

        List<String> steps = new ArrayList<>();
        int m = A.length;
        int n = A[0].length;
        int row = 0;

        steps.add("original matrix\n" + MatrixPrinter.toString(A));

        for (int col = 0; col < n && row < m; col++) {
            int pivotRow = -1;
            for (int num = row; num < m; num++) {
                if (Math.abs(A[num][col]) > 1e-9) {
                    pivotRow = num;
                    break;
                }
            }
            if (pivotRow == -1) {
                continue;
            }

            if (pivotRow != row) {
                double[] temp = A[pivotRow];
                A[pivotRow] = A[row];
                A[row] = temp;
                steps.add(String.format("swap %d row and %d row\n%s", pivotRow + 1, row + 1, MatrixPrinter.toString(A)));
            }

            double pivot = A[row][col];
            if (Math.abs(A[row][col] - 1.0) > 1e-9) {
                for (int j = col; j < n; j++) {
                    A[row][j] /= pivot;
                }
                steps.add(String.format(("dividing %d row by pivot %.4f\n%s"), row + 1, pivot, MatrixPrinter.toString(A)));
            }

            for(int i = row + 1; i < m; i++) {
                double factor = A[i][col];
                if (Math.abs(factor) > 1e-9) {
                    for (int j = col; j < n; j++) {
                        A[i][j] -= factor * A[row][j];
                    }
                    steps.add("reduce by pivot row");
                }
            }
            row++;
        }
        steps.add(String.format("final result: \n%s", MatrixPrinter.toString(A)));
        return steps;
    }
}
