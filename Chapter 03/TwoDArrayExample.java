import java.util.Scanner;
public class TwoDArrayExample {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int[][] matrix = new int[2][3];
System.out.println("Enter 6 elements (2 rows and 3 columns):");
// Input
for (int i = 0; i < 2; i++) {
for (int j = 0; j < 3; j++) {
matrix[i][j] = sc.nextInt();
}
}
// Output
System.out.println("Matrix is:");
for (int i = 0; i < 2; i++) {
for (int j = 0; j < 3; j++) {
System.out.print(matrix[i][j] + "\t");
}
System.out.println();
}
sc.close();
}
}
