// nxn matrix attempt 2 – Gaussian elimination & determinant, rank, nullity, rowspace, (and maybe columnspace)

import java.util.Scanner;
public class nxnMatrix2 {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("**********************");
        System.out.println("LINEAR ALGEBRA HELPER");
        System.out.println("**********************");

        double[][] matrix = getMatrix();

        System.out.println();
        System.out.println("Original matrix: ");
        printMatrix(matrix);

        matrix = sortMatrix(matrix);

        for (int i = 0; i < matrix.length; i++) {
            int numZeros = getLeadingZeros(matrix[i]);
            for (int j = i + 1; j < matrix.length; j++) {
                int numNextZeros = getLeadingZeros(matrix[j]);
                if (numZeros == numNextZeros && numZeros < matrix[j].length) {
                    int k = numZeros;
                    double coeff = matrix[j][k]/matrix[i][k];
                    matrix = rowMult(matrix, j, i, coeff);
                    continue;
                }
                else {
                    continue;
                }
                
            }
            matrix = sortMatrix(matrix);
        }

        System.out.println("Row Echelon Form: ");
        printMatrix(matrix);

        boolean isRunning = true;
        int choice;

        while (isRunning) {
            System.out.println("****************");
            System.out.println("1 - Determinant (absolute value)");
            System.out.println("2 - Rank");
            System.out.println("3 - Nullity");
            System.out.println("4 – Exit");
            System.out.println("****************");
            System.out.println("Enter what you want to display: (1-4)");
            choice = scanner.nextInt();

            switch(choice) {
            case 1 -> getDeterminant(matrix);
            case 2 -> getRank(matrix);
            case 3 -> getNullity(matrix);
            case 4 -> isRunning = false; // to terminate programme
            default -> System.out.println("INVALID CHOICE");
        }
        }

        

        scanner.close();
    }

    public static double[][] getMatrix() {
        System.out.println("ENTER YOUR NXN MATRIX");
        System.out.print("Enter the value of n: ");
        int n = scanner.nextInt();
        double[][] matrix = new double[n][n];

        for (int i = 0; i < n; i++) {
            System.out.println();
            System.out.println("Please enter the values of row #" + (i+1) + ": ");
            double[] row = new double[n];
            for (int j = 0; j < n; j++) {
                row[j] = scanner.nextDouble();
            }
            matrix[i] = row;
    
        }

        return matrix;
    } 

    public static void printMatrix(double[][] matrix) {
        System.out.println();
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                System.out.print(matrix[i][j] + " ");   
            }
            System.out.println();
        }
        System.out.println();
    }

    public static int getLeadingZeros(double[] rowNum) {
        int numOfZeros = 0;
      /*  if (rowNum[0] == 0) {
            numOfZeros += 1; // checks first row for leading 0
        }
        for(int i = 1; i < rowNum.length;i++) {
            if (rowNum[i] == 0 && rowNum[i - 1] == 0) {
                numOfZeros += 1; // checks
            }
            else {
                continue;
            }
        } */
        for (int i = 0; i < rowNum.length; i++) {
            if (rowNum[i] != 0) {
                break;
            }
            else {
                numOfZeros += 1;
                continue;
            }
        }
        
        return numOfZeros;

    }

    public static double[][] rowMult(double[][] matrix, int rowNum1, int rowNum2, double coeff) {
        for (int i = 0; i < matrix.length; i++) {
                matrix[rowNum1][i] = matrix[rowNum1][i] - coeff*matrix[rowNum2][i];
            }
        System.out.println();
        System.out.println("R" + (rowNum1 + 1) + " - " + coeff + "R" + (rowNum2 + 1) + ": ");
        printMatrix(matrix);
        return matrix;
    }

    public static double[][] rowSwap(double[][] matrix, int rowNum1, int rowNum2) {
        double[] temp = matrix[rowNum1];
        matrix[rowNum1] = matrix[rowNum2];
        matrix[rowNum2] = temp;
        
        return matrix;
    }

    public static double[][] sortMatrix(double[][] matrix) {
        // sorts matrix based on leading 0s
        for (int i = 0; i < matrix.length; i++) {
            int rowZeros = getLeadingZeros(matrix[i]);
                for (int j = i + 1; j < matrix.length; j++) {
                int nextRowZeros = getLeadingZeros(matrix[j]);
                if (nextRowZeros < rowZeros) {
                    rowSwap(matrix, i, j);
                    System.out.println();
                    System.out.println("R" + (i + 1) + "<->" + "R" + (j + 1) + ": ");
                    printMatrix(matrix);
                    i = -1;
                    break;
                }
            }
        }
        return matrix;
    }

    public static void getDeterminant(double[][] matrix) {
        double det = 1;
        for (int i = 0; i < matrix.length; i++) {
            det = det * matrix[i][i];
        }
        System.out.println("****************");
        System.out.println("Determinant: " + Math.abs(det));
        System.out.println("****************");
    }

    public static int getRankValue(double[][] matrix) {
        int rank = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (double num : matrix[i]) {
                if (num != 0) {
                    rank += 1;
                    break;
                }
                else {
                    continue;
                }
            }
        }
        return rank;
    }

    public static void getRank (double[][] matrix) {
        int rank = getRankValue(matrix);
        System.out.println("****************");
        System.out.println("Rank: " + rank);
        System.out.println("****************");
    }

    public static void getNullity (double[][] matrix) {
        int rank = getRankValue(matrix);
        int nullity = matrix.length - rank;
        System.out.println("****************");
        System.out.println("Nullity: " + nullity);
        System.out.println("****************");
    }

   /*  public static boolean getZeroRow(double[] row) {
        int n = row.length;
        double[] zero = new double[n];

        if (row == zero) {
            return true;
        }
        else {
            return false;
        }
    }

    public static void getNumSolutions(double[][] matrix) {
        System.out.println("Enter vector of length n: ");
        System.out.println();
        double[] vec = new double[matrix.length];
            for (int j = 0; j < matrix.length; j++) {
                vec[j] = scanner.nextDouble();
            }
        
    }

    public static void getRowSpace(double[][] matrix) {
        int n = matrix.length;
        double[][] rowSpace = new double[n][];
        for (int i = 0; i < matrix.length;i++) {
            boolean zero = getZeroRow(matrix[i]);
            if (zero == false) {
                rowSpace[i] = matrix[i];
            }
        }

        System.out.println("****************");
        System.out.print("Rowspace: ");
        printMatrix(rowSpace);
        System.out.println("****************");

    }*/


}







