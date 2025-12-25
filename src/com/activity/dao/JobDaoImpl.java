package com.activity.dao;
import java.util.Arrays;


import com.activity.beans.*;


//implementation of dao layer
public class JobDaoImpl {
	private static Job[] jobs;
	private static int cnt;
    static {
    	jobs=new Job[10];
    	jobs[0]=new Job("Software", "abcdef", 2, 3, 2004, "completed");
		jobs[1]=new PriorityJob("Coding","owner-abcd", "medium", "monitor-xyz");
		jobs[2]=new MultiOwnerJob("Architecture", "efgh", "xyz");
		cnt=3;
    }
    
//storing objects of Job,Priorityjob,Multiownerjob
public static void addJobObject(Job ob)
{
	
	jobs[cnt]=ob;
	cnt++;
}
//getting details of all objects
public Job[] getAllDetails() 
     {
	 return Arrays.copyOfRange(jobs, 0, cnt);
     }
}



