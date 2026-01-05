package arrays;
import java.util.*;
class MatrixTraversal{
    static void traverse(int[][] matrix){
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                System.out.print(matrix[i][j]+" ");
            }
        }
    }
    public static void main(String[] args) {
        int[][] matrix=new int[5][5];
        Scanner obj=new Scanner(System.in);
        for(int i=0;i<5;i++){
            for(int j=0;j<5;j++){
                matrix[i][j]=obj.nextInt();
            }
        }
        obj.close();
        traverse(matrix);    
    }
}