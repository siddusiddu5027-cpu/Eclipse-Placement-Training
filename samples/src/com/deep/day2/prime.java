package com.deep.day2;

import java.util.Scanner;
public class prime {
	public static void main(String[] args)
	{
		Scanner sc= new Scanner(System.in);
		int cnt=0;
		System.out.println("Enter Number:");
		int num= sc.nextInt();
		for(int i=2; i<num; i++)
		{
			if(num%2==0) {
				cnt++;
			}
			
		}
		if(cnt==0)
		{
			System.out.println("Prime");
		}
		else
		{
			System.out.println("Not Prime");
		}
		sc.close();
		
		
	}

}