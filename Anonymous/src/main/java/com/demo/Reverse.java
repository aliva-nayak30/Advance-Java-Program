package com.demo;
import java.util.Scanner;
public class Reverse {
    static int reversenumber(int num){
        int rev =0;
        while (num!= 0) {
        int digit=num%10;
        rev=rev *10 +digit;
        num=num/10;
        }
        return rev;
    }
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.print("Size of array");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("Enter number of elements");
        for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
        arr[i]=reversenumber(arr[i]);
        }
        for( int i=0;i<n/2;i++){
           int temp=arr[i];
            arr[i] = arr[n - 1 - i];
            arr[n - 1 - i] = temp;
        }
        for(int i=0;i<n;i++){
            System.out.println(arr[i] + " ");
        }
    }
    }

