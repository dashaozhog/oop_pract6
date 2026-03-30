public class Program {

    public static void main(String[] args){
    Matrix mtrx1 = new Matrix();
    mtrx1.fill();
    mtrx1.print();

    Matrix mtrx2 = new Matrix(2,2);
    mtrx2.fill(2);
    mtrx2.add(mtrx1);
    mtrx2.print();

    Matrix mtrx3 = new Matrix(5,5);
    double[] row = {1.2, 3.4, 5.6, 6.7, 8.9};
    mtrx3.fill(row);
    mtrx3.print();
    }
}
