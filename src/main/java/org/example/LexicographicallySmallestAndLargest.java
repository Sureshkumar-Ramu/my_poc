package org.example;


import java.util.Scanner;

public class LexicographicallySmallestAndLargest {

        public static String getSmallestAndLargest(String s, int k) {
            String smallest = "";
            String largest = "";

            // Complete the function
            // 'smallest' must be the lexicographically smallest substring of length 'k'
            // 'largest' must be the lexicographically largest substring of length 'k'


            StringBuilder builder=new StringBuilder(smallest);
            builder.reverse().toString();

            return smallest + "\n" + largest;
        }


        public static void main(String[] args) {


            Scanner sc=new Scanner(System.in);
            String A=sc.next();
            /* Enter your code here. Print output to STDOUT. */

            String reverse="";
            for(int i=A.length()-1;i>=0;i-- ){
                reverse+=A.charAt(i);
            }

            System.out.println(reverse);

            if(A.equalsIgnoreCase(reverse)){
                System.out.println("Yes");
            }else{
                System.out.println("No");
            }
        }
    }

