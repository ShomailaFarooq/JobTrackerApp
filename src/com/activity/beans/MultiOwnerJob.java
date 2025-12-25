package com.activity.beans;

public class MultiOwnerJob extends Job{
	
	private String secondOwner;
	
	  //constructor with mandatory fields
		public MultiOwnerJob(String jobName, String owner, String secondOwner) {
			super(jobName, owner);
			this.secondOwner=secondOwner;
			
		}
		
		//constructor with all fields
		public MultiOwnerJob(String jobName, String owner, int effort, int monthOfCreation, int yearOfCreation,
				String status,String secondOwner) {
			super(jobName, owner, effort, monthOfCreation, yearOfCreation, status);
			this.secondOwner = secondOwner;
			}


	public String getSecondOwner() {
		return secondOwner;
	}


	public void setSecondOwner(String secondOwner) {
		this.secondOwner = secondOwner;
	}

	public String showDetails() {
		return super.showDetails()+"MultiOwnerJob [secondOwner=" + secondOwner + "]";
	}

	

	

}
