package com.activity.beans;

public class PriorityJob extends Job{
	
	private String priority;
	private String monitoredBy;

    //constructor with mandatory fields
	public PriorityJob(String jobName, String owner, String priority, String monitoredBy) {
		super(jobName, owner);
		this.priority = priority;
		this.monitoredBy = monitoredBy;
	}
	//constructor with all fields
	
	public PriorityJob(String jobName, String owner, int effort, int monthOfCreation, int yearOfCreation,
			String status,String priority, String monitoredBy) {
		super(jobName, owner, effort, monthOfCreation, yearOfCreation, status);
		this.priority = priority;
		this.monitoredBy = monitoredBy;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public String getMonitoredBy() {
		return monitoredBy;
	}

	public void setMonitoredBy(String monitoredBy) {
		this.monitoredBy = monitoredBy;
	}

	public String showDetails() {
		return super.showDetails()+"PriorityJob [priority=" + priority + ", monitoredBy=" + monitoredBy + "]";
	}

	
	
	
}
