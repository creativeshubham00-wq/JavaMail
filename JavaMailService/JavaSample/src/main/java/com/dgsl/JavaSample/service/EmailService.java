package com.dgsl.JavaSample.service;

import com.dgsl.JavaSample.request.EmailRequest;

public interface EmailService {

	// Method
	// To send a simple email
	public String sendSimpleMail(EmailRequest details);

	// Method
	// To send an email with attachment
	public String sendMailWithAttachment(EmailRequest details);

	// Method
	// To send an email add with attachment
	public String sendMailAdd(EmailRequest emailRequest);

}
