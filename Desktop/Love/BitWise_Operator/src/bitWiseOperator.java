public class bitWiseOperator {
    public static void main(String[] args) {

//        int a = 5;
//        int b = 6;
//
//        System.out.println("And Operator: "+ (a & b)  );
//        System.out.println("Or Operator: "+ (a | b)  );
//        System.out.println("Xor Operator: "+ (a ^ b)  );
//        System.out.println("Bit NOT Operator: "+ (~a)  );

//        int n = 1;
//        int i;
//        System.out.println("Square of 2 is ");
//        for(i = 1; i<=34; i++){
//            n = n <<1;
//
//            System.out.println("2 X "+ (i) + " = " + n);
//            System.out.println();

//        int n = 100;
//
//        for (int i = 1; i<= 10; i++){
//            n = n >>> 1;
//            System.out.println(n);
//            System.out.println();
//
//        }


         int n = 10;

         if((n & 1) == 0){
             System.out.println("Even Number");
         }
         else{
             System.out.println("Odd Number");
         }
    }
}
