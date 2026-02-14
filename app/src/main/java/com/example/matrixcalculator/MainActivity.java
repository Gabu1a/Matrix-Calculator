package com.example.matrixcalculator;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class MainActivity {

    public static void main(String[] args) {
        try {
            double[][] matrix = readMatrixFromFile("matrix.txt");
            printMatrix(matrix);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static double[][] readMatrixFromFile(String filename) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        int rank = Integer.parseInt(reader.readLine());
        double[][] matrix = new double[rank][rank];
        String line;
        int row = 0;
        while ((line = reader.readLine()) != null) {
            String[] values = line.trim().split("\\s+");
            for (int col = 0; col < rank; col++) {
                matrix[row][col] = Double.parseDouble(values[col]);
            }
            row++;
        }
        reader.close();
        return matrix;
    }

    public static void printMatrix(double[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
