
import java.util.Scanner;
public class qus_7 {

    public static void main( String[] args){

    Scanner sc = new Scanner(System.in);
    int a ;
    int positive_count=0;
    int negative_count=0;
     int zero = 0;

     int choice;

     do {
         System.out.println("Enter your no. : ");

         int num = sc.nextInt();
          if(num>0)
              positive_count ++;
          else if (num<0)
              negative_count ++;
          else
                      zero ++;
         System.out.println("Do you want to continue ? if yes =1/ No = 0");



          choice = sc.nextInt();
     }
      while(choice ==1);

        System.out.println(positive_count);
        System.out.println(negative_count);
        System.out.println(zero);







}}
