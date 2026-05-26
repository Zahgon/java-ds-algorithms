package com.anthonynsimon.algorithms.arrays;

public final class NullifyMatrix {

    public static int[][] nullify(int[][] matrix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean hasUniformRows(int[][] matrix) {
        int rowLength = matrix[0].length;
        for (int i = 0; i < matrix.length; i++) {
            if (matrix[i].length != rowLength) {
                return false;
            }
        }
        return true;
    }

    private static void scanAndMarkNullable(int[][] matrix, boolean[] nullableRows, boolean[] nullableColumns) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == 0) {
                    nullableRows[i] = true;
                    nullableColumns[j] = true;
                }
            }
        }
    }

    private static void nullifyRows(int[][] matrix, boolean[] nullableRows) {
        for (int rowIndex = 0; rowIndex < nullableRows.length; rowIndex++) {
            if (nullableRows[rowIndex]) {
                for (int columnIndex = 0; columnIndex < matrix[0].length; columnIndex++) {
                    matrix[rowIndex][columnIndex] = 0;
                }
            }
        }
    }

    private static void nullifyColumns(int[][] matrix, boolean[] nullableColumns) {
        for (int columnIndex = 0; columnIndex < nullableColumns.length; columnIndex++) {
            if (nullableColumns[columnIndex]) {
                for (int rowIndex = 0; rowIndex < matrix.length; rowIndex++) {
                    matrix[rowIndex][columnIndex] = 0;
                }
            }
        }
    }
}
