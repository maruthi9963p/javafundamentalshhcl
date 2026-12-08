package org.example.fundamental;
import java.util.Scanner;

public class factorial {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long fact =1;
        if(n<0){
            System.out.println("factorial is not defined");
        }
        for(int i=1;i<n;i++){
            fact = fact*i;

        }
        System.out.println(fact);


    }
}
