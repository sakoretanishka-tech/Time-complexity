import java.util.Scanner;

public class TimeComplexity1 {

    static int[] a = {0,1,2,3,4,5,6,7,8,9};
    static int n = a.length;

   
    static void visit(int i) {
        if (i >= n) {
            return;
        }
        visit(2 * i + 1);
        System.out.print(a[i] + " ");
        visit(2 * i + 2);
    }

    static void Search(int key) {
        int i = 0;
        int flag = 0;

        while (i < n) {
            if (a[i] == key) {
                System.out.println("Key found at index " + i);
                System.out.print("Visit : ");
                //visit(i);
                flag = 1;
                break;
            }
            i++;
        }

        if (flag == 0) {
            System.out.println("Key not found");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER KEY: ");
        int key = sc.nextInt();
        Search(key);
    }
}
