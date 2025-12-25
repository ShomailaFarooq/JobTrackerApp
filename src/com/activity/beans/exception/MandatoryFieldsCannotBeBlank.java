package com.activity.beans.exception;

public class MandatoryFieldsCannotBeBlank extends Exception {

	public MandatoryFieldsCannotBeBlank() {
		super();
		
	}

	public MandatoryFieldsCannotBeBlank(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
		
	}

	public MandatoryFieldsCannotBeBlank(String message, Throwable cause) {
		super(message, cause);
		
	}

	public MandatoryFieldsCannotBeBlank(String message) {
		super(message);
		
	}

	public MandatoryFieldsCannotBeBlank(Throwable cause) {
		super(cause);
		
	}

}
