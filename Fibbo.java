package DSA;

import java.util.ArrayList;
import java.util.Scanner;

public class Fibbo {

    public static int[] itrFibbo(int n){

        int[] arr = new int[n];
        arr[0] = 0;
        arr[1] = 1;
        for(int i=2;i<n;i++){
            arr[i] = arr[i-1]+arr[i-2];
        }
        return arr;
    }


    public static int recFibbo(int n){
        if(n==0)
            return 0;
        else if(n==1)
            return 1;
        else
            return recFibbo(n-2)+recFibbo(n-1);

    }

    public static void solve(int n){
        int first = 0 ;
        int second = 1 ;
        System.out.print(first+" "+second+" ");
        int sum = 0;

        for(int i=2;i<n;i++){
            sum = first+second;
            System.out.print(sum+ " ");
            first = second;
            second = sum;
        }


    }

    public static void main(String[] args) {

        int n = 5;
        for(int i=0;i<n;i++){
            System.out.print(recFibbo(i)+ " ");
        }
        System.out.println();

        int[] ans = itrFibbo(n);

        for(int i: ans)
            System.out.print(i+ " ");
        System.out.println();
        solve(n);

    }
}
