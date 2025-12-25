package com.activity.test;

import java.util.Scanner;

import com.activity.service.JobServiceImpl;

//implementation of UI layer

public class TestJob {
	public static void main(String[] args)
	{
		//acceptance of data
		Scanner sc=new Scanner(System.in);
		JobServiceImpl service=new JobServiceImpl();
		System.out.println("Choose the type of job you wish to enter details for:");
		System.out.println("1.Priority Job\n2.Multi Owner Job");
		int choice=sc.nextInt();
		service.acceptData(choice);
		
		//display data
		
		System.out.println("Displaying data for all objects: ");
		service.display();
		}

	}
		



