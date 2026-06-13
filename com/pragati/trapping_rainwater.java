
//                              _____
//                             |     |
//                             |     |
//                 ______      |     |     -------> BAR
  //     ____     |     |      |     |
   //   |    |____|     |      |     |         Given n non - negative integers
   //   |    |    |     |      |     |         representing an elevation map where
//      |    |    |     |______|     |         width of each bar = 1, compute how much water trap ?
//
package com.pragati;
public class trapping_rainwater {


    public static int trappedWaterCal(int num []) {
        // calculate right max boundary
        int n = num.length;

        int rm[] = new int[n];
        rm[n - 1] = num[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rm[i] = Math.max(num[i], rm[i + 1]);
        }

        // calculate left max boundary
        int lm[] = new int[n];

        lm[0] = num[0];
        for (int i = 1; i < n; i++) {

            lm[i] = Math.max(num[i], lm[i - 1]);


        }

        int trapwater = 0;

        for (int i = 0; i < n; i++) {

            int water_level = Math.min(rm[i], lm[i]);

            trapwater = trapwater + (water_level - num[i]);
        }

        return trapwater;

    }

        public static void main(str[] args){


        int num [] = {4,0,0,0,4};

        trappedWaterCal(num);

            System.out.println(trappedWaterCal(num));

        }



    }








