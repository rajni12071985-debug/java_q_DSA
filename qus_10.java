import java.util.Scanner;

public class qus_10 {


    public static void main(String[] args){


        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();


        int one = 0;
        int two = 1;
        int next ;
        System.out.println(one);
        System.out.println(two);

        for(int i = 1;i<=n;i++){

            next = one+two;
            System.out.println(next);

            one = two;
            two= next;
        }



    }
}
