package TWODarray;

import java.util.Scanner;

public class basics {

    static void printArray(int arr[][]){
        for (int i = 0; i< arr.length;i++){
            for (int j = 0; j< arr[i].length;j++){
                System.out.print(" "+arr[i][j]);
            }
            System.out.println();
        }
    }
    static void main(String[] args) {

//        int arr[][] = {{1, 2, 3},
//                       {4, 5, 6},
//                       {7, 8, 9}
//                                };

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows :");
        int x = sc.nextInt();
        System.out.println("Enter the number of columns :");
        int y = sc.nextInt();

        int arr[][] = new int[x][y]; // giving number of rows is compulsory but [] of columns can be empty [y].

        for (int i = 0; i< arr.length;i++){
            for (int j = 0; j< arr[i].length;j++){
                System.out.println("row "+(i)+" column "+(j));
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println(arr.length);
        System.out.println(arr[0].length);
        printArray(arr);
    }
}
