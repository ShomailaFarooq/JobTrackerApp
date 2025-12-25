package com.activity.service;
import com.activity.beans.*;
import com.activity.dao.*;


import java.util.Scanner;

//implementation of service layer
public class JobServiceImpl {
JobDaoImpl jdao;
	

	public JobServiceImpl() {
		super();
		jdao=new JobDaoImpl(); //creating dao object
	}

	 //accept
       public void acceptData(int ch1)
	    {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter job name");
		String name=sc.next();
		System.out.println("enter owner name");
		String owner=sc.next();
		System.out.println("enter efforts required in months");
		int effort=sc.nextInt();
		System.out.println("enter month of creation");
		int monthOfCreate=sc.nextInt();
		System.out.println("enter year of creation");
		int yearOfCreate=sc.nextInt();
		System.out.println("enter status-not started/ work in progress/ completed");
		String status=sc.next();
		switch(ch1)
		{ 
		  case 1: 
			  System.out.println("Enter priority-low/medium/high");
		      String priority=sc.next();
		      System.out.println("Enter Job monitored by: ");
		      String monitoredBy=sc.next();
		      Job ob1=new PriorityJob(name, owner, effort, monthOfCreate, yearOfCreate, status, priority, monitoredBy);
		      JobDaoImpl.addJobObject(ob1);
		      break;
		  case 2: 
			  System.out.println("Enter second owner");
		      String secondOwner=sc.next();
		      Job ob2=new MultiOwnerJob(name, owner, effort, monthOfCreate, yearOfCreate, status, secondOwner);
		      JobDaoImpl.addJobObject(ob2);
		      break;
		default:
			  System.out.println("Please make a choice!"); break;
		}
	    }
		
		
		//display on all objects of array
		public void display()
		{
				Job[] arr=jdao.getAllDetails();
				for(Job s:arr) {
					System.out.println(s.showDetails());
				}
		}
	
	}

