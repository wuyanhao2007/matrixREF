package com.yanhao.logic;

import java.util.ArrayList;
import java.util.List;


public class MatrixRREF {

    public static void main(String[] args) {
        double[][] A = {
                {1, 2, -1, 4},
                {2, 3, 0 ,3 },
                {-1, 0, 2, 1 }
        };
        List<String> steps = reduceToRREF(A);
        for(String s : steps){
            System.out.println(s);
        }
    }


    public static List<String> reduceToRREF(double[][] A){

        List<String> Step = new ArrayList<>();
        A = MatrixREF.REFLogic(A);
        int m = A.length;
        int n = A[0].length;
        Step.add(String.format("REF \n%s", MatrixPrinter.toString(A)));

        for (int i = m - 1; i >= 0; i--) {
            int pivotCol = -1;
            for (int j = 0; j < n; j++) {
                if (Math.abs(A[i][j]) > 1e-9) {
                    pivotCol = j;
                    break;
                }
            }
            if (pivotCol == -1) continue;

            for (int row = i - 1; row >= 0; row--) {
                double factor = A[row][pivotCol];
                if (Math.abs(factor) > 1e-9) {
                    for (int col = pivotCol; col < n; col++) {
                        A[row][col] -= factor * A[i][col];
                    }
                }
            }
        }
        Step.add(String.format("RREF \n%s", MatrixPrinter.toString(A)));
        return Step;
    }
}
