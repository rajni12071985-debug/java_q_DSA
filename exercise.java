
import java.util.Scanner;

public class exercise {

    public static int AvgOfThree( int a , int b , int c ){

        int avg = (a+b+c)/3;
        return avg;

    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        System.out.println(AvgOfThree(a,b,c));


    }


    public static class qus_9 {


        public static void main(String[] args){

          int a = 12;
           int b= 18;
           int GCD = 1;


           for(int i = 1; i<=Math.min(a,b) ;i++){

               if(a%i==0 && b%i==0){

                   GCD =i;
               }
           }


            System.out.println(GCD);









        }
    }
}
