import java.util.Arrays;
import java.util.Scanner;

public class task {
    public static void main(String[] args){
        int[] num = {2,5,8,3,4,6,10,15,20,1,11};
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int x = input.nextInt();
        for(int i = 0;i <num.length;i++){
            if(x == num[i]){
                System.out.println(i);
            }
        }
        System.out.print("Enter two indexes to swap: ");
        int index1 = input.nextInt();
        int index2 = input.nextInt();
        int tempNum = num[index1];
        num[index1] = num[index2];
        num[index2] = tempNum;
        System.out.println("After swap: " + Arrays.toString(num));

        Arrays.sort(num);
        System.out.println("Ascending: " + Arrays.toString(num));
        System.out.print("Descending: [");
        for (int i = num.length - 1; i >= 0; i--) {
            System.out.print(num[i]);
            if (i > 0) System.out.print(", ");
        }
        System.out.println("]");

        
        System.out.print("Enter number for linear search: ");
        int y = input.nextInt();
        for (int i = 0; i < num.length; i++) {
            if (num[i] == y)
                System.out.println(y + "is found at index " + i);
        }

        
    }
}
