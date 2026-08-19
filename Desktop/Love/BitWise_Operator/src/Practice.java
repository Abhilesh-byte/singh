import java.util.Scanner;
public class Practice {
    public static void main(String [] args){

//        System.out.println(5 & 6)

//        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//        int m = sc.nextInt();
//
//        System.out.println("output using bitWise AND operator: "+(n & m));
//        System.out.println("output using bitWise OR operator: "+(n | m));
//        System.out.println("output using bitWise XOR operator: "+(n ^ m));
//        System.out.println("output using bitWise NOT AND operator: "+(~ m));
//        System.out.println("output using bitWise Left Shift operator: "+(m<<1));
//        System.out.println("output using bitWise Right Shift operator: "+(m>>1));

//        Q>  Check if a number is even using bitwise

//        int n = 5;
//        int m = 8;

//        if((n & 1) == 0){
//            System.out.println("number is even");
//
//        }
//        else{
//            System.out.println("number is odd");
//        }


//      Q>  Swap two numbers using XOR
//        System.out.println("before value of n: "+ n);
//        System.out.println("before value of m: "+ m);
//
//        n = 5^8;
//        m = (5^8)^8;
//        n = ((5^8)^8)^5^8;
//        System.out.println(" After Swap number using XOR opeator: "+ n);
//        System.out.println(" After Swap number using OR opeator: "+ m);

        // Find the unique element(all Others appear twice)

//        int[] arr = {36,32,31,36,32,31};
//
//        int UniqueElement = 0;
//
//        for(int i = 0; i<arr.length; i++){
//            UniqueElement ^= arr[i];
//
//        }
//        System.out.println("this is unique element: "+ UniqueElement);


        int n = 13;
        int count = 0;

        while (n > 0) {
            n = n & (n - 1); // Clears the rightmost set bit
            count++;
        }
        System.out.println(count);





//


    }
}
