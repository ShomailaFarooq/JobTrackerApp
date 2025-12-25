package com.activity.beans;

import com.activity.beans.exception.MandatoryFieldsCannotBeBlank;

public class Job {
	private String jobName; //mandatory
	private String owner; //mandatory
	private int effort; //in months
	private int monthOfCreation;
	private int yearOfCreation;
	private String status;
	private String jobId;
	static int jobCounts;
	static {
		jobCounts=0;
	}

	//no argument constructor throws exception
	public Job() throws MandatoryFieldsCannotBeBlank{
		throw new MandatoryFieldsCannotBeBlank("Mandatory Fields Cannot Be Blank!");
	}
	
	//parameterized constructor with mandatory fields 
	public Job(String jobName,String owner)
	{
		this.jobName=jobName;
		this.owner=owner;
		jobCounts++;
	}
	
	//parameterized constructor with all fields
      public Job(String jobName, String owner, int effort, int monthOfCreation, int yearOfCreation, String status)
      {
		this(jobName,owner);//calling parameterized constructor with mandatory fields 
		this.effort = effort;
		this.monthOfCreation = monthOfCreation;
		this.yearOfCreation = yearOfCreation;
		this.status = status;
		jobCounts++;
	}
      //getters and setters
      
      public String getJobName() {
		return jobName;
	}

	public void setJobName(String jobName) {
		this.jobName = jobName;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public int getEffort() {
		return effort;
	}

	public void setEffort(int effort) {
		this.effort = effort;
	}

	public int getMonthOfCreation() {
		return monthOfCreation;
	}

	public void setMonthOfCreation(int monthOfCreation) {
		this.monthOfCreation = monthOfCreation;
	}

	public int getYearOfCreation() {
		return yearOfCreation;
	}

	public void setYearOfCreation(int yearOfCreation) {
		this.yearOfCreation = yearOfCreation;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getJobId() {
		jobId=jobName + "_" + jobCounts;
		return jobId;
	}

	/*public void setJobId(String jobId) {
		this.jobId = jobId;
	}*/

	public static int getJobCounts() {
		return jobCounts;
	}

	public static void setJobCounts(int jobCounts) {
		Job.jobCounts = jobCounts;
	}
	
	
	//show details

	public String showDetails() {
		return "Job [jobName=" + jobName + ", owner=" + owner + ", effort=" + effort + ", monthOfCreation="
				+ monthOfCreation + ", yearOfCreation=" + yearOfCreation + ", status=" + status + ", jobId=" + getJobId()
				+ "]";
	}	

}
