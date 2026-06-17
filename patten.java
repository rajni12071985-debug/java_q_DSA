package com.pragati;
import java.util.Scanner;

public class patten {

    public static void main(str[] args) {
//        int n = 5;
//        for( int i =1; i<=n; i++){
//
//        for(int j=1;j<=n;j++) {
//            System.out.print("*");
//        }
//            System.out.println();
//        }

        //------------------------------------------------------------
//          int k = 5;
//          int x = 4;
//          for (int l = 1; l<=k; l++ ){
//              for(int m = 1; m<=x ;m++){
//                  if(l== 1 || m== 1 || l==k|| m==x){
//                      System.out.print("*");}
//                      else
//                      System.out.print(" ");
//
//                  }
//              System.out.println();
//              }

        //-----------------------------------------------------
        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        for (int i=1; i<=n;i++){
//
//        for(int j =1; j<=i; j++) {
//            System.out.print("*");
//        }
//            System.out.println();
//        }
// -----------------------------------------------------------------
//        int n = sc.nextInt();
//        for(int i =1; i<=n;i++){
//            for(int j= 1 ; j<=n-i+1;j++){
//                System.out.print("*");
//            }
//           System.out.println();
//       }
        //------------------------------------------------------------
//
//        int n = sc.nextInt();
//        for(int i =1; i<=n;i++){
//            for(int j = 1; j<=n-i;j++){
//                System.out.print(" ");
//            }
//          for(int k=1; k<=i;k++){
//              System.out.print("*");
//          }
//
//            System.out.println();
//        }
        //------------------------------------------------------------
//               int n = sc.nextInt();
//               for(int i =1; i<=n;i++){
//                   for(int j = 1; j<=i;j++){
//                       System.out.print(j);
//                   }
//                   System.out.println();
//               }
        //-----------------------------------------------------------
//
//        int n = sc.nextInt();
//        for(int i =n; i>=1;i--){
//            for(int j = 1; j<=i;j++){
//                System.out.print(j);
//            }
//            System.out.println();
//        }
        //-------------------------------------------------------------------
//              int num = 1;
//        int n = sc.nextInt();
//        for(int i =1; i<=n;i++){
//            for(int j = 1; j<=i;j++){
//                System.out.print(num);
//                   num++;
//            }
//            System.out.println();
//
//        }
        //-------------------------------------------------------------------
//        int n = sc.nextInt();
//        for (int i = 1; i <= n; i++) {
//            for (int j = 1; j <= i; j++) {
//                if ((j + i) % 2 == 0) {
//                    System.out.print("1");
//                } else
//                    System.out.print("0");
//
//            }
//            System.out.println();
//        }
        //---------------------------------------------------------------------------
//        int n = sc.nextInt();

        // 1 st part
//        for (int i = 0; i < n; i++) {
//            for (int j = 0; j < i; j++) {
//                System.out.print("*");
//            }
//
//            // Space
//
//            for (int j = 0; j < 2 * (n - i); j++) {
//                System.out.print(" ");
//            }

            // 2nd star
//            for (int k = 0; k < i; k++) {
//                System.out.print("*");
//            }
//
//            System.out.println();
//
//        }
    // lower part
//
//        for (int i = n; i > 0; i--) {
//            for (int j = 0; j < i; j++) {
//                System.out.print("*");
//            }
//
//
//            for (int j = 0; j < 2 * (n - i); j++) {
//                System.out.print(" ");
//            }
//            for (int k = 0; k < i; k++) {
//                System.out.print("*");
//            }
//
//            System.out.println();
//
//        }


        //---------------------------------------------------------------------------------------

//        int n = sc.nextInt();
//
//
//        for (int i =1; i<=n; i++){
//            for(int j =1; j<=(n-i);j++){
//                System.out.print(" ");
//            }
//        for(int k= 1; k<=n;k++){
//            System.out.print("*");
//        }
//            System.out.println();
//        }


        //-------------------------------------------------------------------------------------


//        int n = sc.nextInt();
//spaces
//        for(int i = 1; i<= n ; i++){
//            for(int j = 1 ; j<=(n-i); j++){
//                System.out.print(" ");
//            }
//            for(int j = 1 ;j<=n;j++){
//             if(i==1|| i== n || j==1|| j== n){
//                 System.out.print("*");}
//
//             else
//                 System.out.print(" ");
//             }
//            System.out.println();
//
//
//            }

//         int n = sc.nextInt();
//
//         for( int i = 1; i<=n; i++){
//             for(int j = 1 ; j<=(n-i);j++){
//                 System.out.print(" ");
//             }
//
//         for(int j= 1; j<=i;j++){
//
//             System.out.print(i+" ");
//         }
//
//             System.out.println();
//
//         }

        //---------------------------------------------------------------------
//;
//            int n = sc.nextInt();
//            for(int i = 1;i<=n;i++){
//
//                for(int j = 1;j<=n-i;j++){
//                    System.out.print(" ");
//                }
//
//                for(int j =i; j>=1;j--){
//                    System.out.print(j);
//
//                }
//
//
//                for(int j =2; j<=i;j++) {
//                    System.out.print(j);
//                }
//                System.out.println();
//            }

            //---------------------------------------------------------------------


        int n = sc.nextInt();

        for(int i = 1; i<= n ; i++){
            for(int j = 1 ; j<= (n-i); j++){
                System.out.print(" ");
            }

            for(int j = 1; j<= i ; j++){
                System.out.print("*");
            }
            for(int j = 2; j<=(i-1); j++){
                System.out.print("*");
            }

            System.out.println();
        }
        for(int i =n; i>=1; i--){
            for(int j = 1 ; j<= (n-i); j++){
                System.out.print(" ");
            }

            for(int j = 1; j<= i ; j++){
                System.out.print("*");
            }
            for(int j = 2; j<=(i-1); j++){
                System.out.print("*");
            }

            System.out.println();}

        }
    }



