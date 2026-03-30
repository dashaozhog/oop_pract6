//1. Створити клас Matrix. Поля: rows (int), cols (int), data (двовимірний
//масив double[][]).
//2. Створити конструктори: default (створює матрицю 2х2, заповнену
//нулями) та параметризований ((int r, int c), створює матрицю r на c).
//3. Перевантажити метод fill(): один метод заповнює матрицю вказаним
//числом, інший – випадковими числами.
//4. Створити метод add(Matrix other), який додає до поточної матриці
//іншу (якщо їхні розміри збігаються).
//5. У main продемонструвати всі конструктори та методи.

import java.io.Console;
import java.util.Random;

public class Matrix {
    public int rows;
    public int cols;
    double[][] data;
    Random random = new Random();

    public Matrix() {
        rows = 2;
        cols = 2;
        data = new double[rows][cols];
    }

    public Matrix(int r, int c) {
        rows = r;
        cols = c;
        data = new double[rows][cols];
    }

    public void fill(double num) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                data[i][j] = num;
            }
        }
    }

    public void fill() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                data[i][j] = random.nextDouble(100);
            }
        }
    }
    public void fill(double[] row){
        if (row.length != cols) {throw new IndexOutOfBoundsException("row length in unappropriate and must me be "+cols);}
        for(int i = 0; i < rows; i++){
            data[i] = row;
        }
    }

    public void add(Matrix mtrx) {
        if (rows == mtrx.rows && cols == mtrx.cols) {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    data[i][j] += mtrx.data[i][j];
                }
            }
        } else {
            throw new IndexOutOfBoundsException("Matrix has to have same size as original!");
        }
    }

    public void print(){
            for(int i = 0; i< rows; i++){
                for(int j = 0; j< cols; j++){
                    System.out.print(data[i][j] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }
