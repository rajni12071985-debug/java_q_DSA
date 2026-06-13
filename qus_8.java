
import java.util.Scanner;

public class qus_8 {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);


          int sum = 1;
        int x = sc.nextInt();
        int n = sc.nextInt();


        for(int i =1;i<=n;i++){

            sum = x*sum;

        }

        System.out.println(sum);
        


    }}

