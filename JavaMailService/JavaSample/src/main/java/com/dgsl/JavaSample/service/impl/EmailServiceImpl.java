package com.dgsl.JavaSample.service.impl;

import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.log;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.dgsl.JavaSample.request.EmailRequest;
import com.dgsl.JavaSample.service.EmailService;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class EmailServiceImpl implements EmailService {

	@Autowired
	private JavaMailSender javaMailSender;

	@Value("${spring.mail.username}")
	private String sender;

	// Method 1
	@Override
	public String sendSimpleMail(EmailRequest emailRequest) {

		log.info("method --> sendSimpleMail");
		// Try block to check for exceptions
		try {

			log.info("inside try block --> sendSimpleMail");
			// Creating a simple mail message
			SimpleMailMessage mailMessage = new SimpleMailMessage();
			log.info("mailMessage -- > " + mailMessage);
			// Setting up necessary emailRequest
			mailMessage.setFrom(sender);
			mailMessage.setTo(emailRequest.getRecipients());
			log.info("emailRequest.getRecipient() -- > " + emailRequest.getRecipients());
			mailMessage.setCc(emailRequest.getCc());
			log.info("emailRequest.getCc() -- > " + emailRequest.getCc());
			mailMessage.setBcc(emailRequest.getBcc());
			log.info("emailRequest.getBcc() -- > " + emailRequest.getBcc());
			mailMessage.setText(emailRequest.getMsgBody());
			log.info("emailRequest.getMsgBody() -- > " + emailRequest.getMsgBody());
			mailMessage.setSubject(emailRequest.getSubject());
			log.info("emailRequest.getSubject() -- > " + emailRequest.getSubject());

			// Sending the mail
			log.info("After mailMessage -- > " + mailMessage);
			javaMailSender.send(mailMessage);

			log.info("Mail Sent Successfully...");
			return "Mail Sent Successfully...";
		}

		// Catch block to handle the exceptions
		catch (Exception e) {
			log.info("Error while Sending Mail");
			log.info("Exception : " + e.getMessage());
			return "Error while Sending Mail";
		}
	}

	// Method 2
	// To send an email with attachment
	@Override
	public String sendMailWithAttachment(EmailRequest emailRequest) {
		// Creating a mime message                                  
		log.info("method --> sendMailWithAttachment");
		MimeMessage mimeMessage = javaMailSender.createMimeMessage();

		MimeMessageHelper mimeMessageHelper;

		try {
			log.info("inside try block --> sendMailWithAttachment");
			// Setting multipart as true for attachments to
			// be send
			mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
			log.info("mimeMessageHelper -- > " + mimeMessageHelper);
			mimeMessageHelper.setFrom(sender);
			mimeMessageHelper.setTo(emailRequest.getRecipients());
			log.info("emailRequest.getRecipient() -- > " + emailRequest.getRecipients());
			mimeMessageHelper.setCc(emailRequest.getCc());
			log.info("emailRequest.getCc() -- > " + emailRequest.getCc());
			mimeMessageHelper.setBcc(emailRequest.getBcc());
			log.info("emailRequest.getBcc() -- > " + emailRequest.getBcc());
			mimeMessageHelper.setText(emailRequest.getMsgBody());
			log.info("emailRequest.getMsgBody() -- > " + emailRequest.getMsgBody());
			mimeMessageHelper.setSubject(emailRequest.getSubject());
			log.info("emailRequest.getSubject() -- > " + emailRequest.getSubject());

			// Adding the attachment
			log.info("before for loop");
			for (String attachmentPath : emailRequest.getAttachment()) {
				FileSystemResource file = new FileSystemResource(new File(attachmentPath));
				mimeMessageHelper.addAttachment(file.getFilename(), file);
				log.info("file.getFilename() -- > " + file.getFilename());
			}

			// Sending the mail
			log.info("After mimeMessageHelper -- > " + mimeMessageHelper);
			javaMailSender.send(mimeMessage);
			log.info("Mail sent Successfully");
			return "Mail sent Successfully";
		}

		// Catch block to handle MessagingException
		catch (MessagingException e) {
			log.info("Error while sending mail!!!");
			// Display message when exception occurred
			return "Error while sending mail!!!";
		}
	}

	@Override
	public String sendMailAdd(EmailRequest emailRequest) {
		log.info("method --> sendSimpleMail");
		// Try block to check for exceptions
		try {

			log.info("inside try block --> sendSimpleMail");
			// Creating a simple mail message
			SimpleMailMessage mailMessage = new SimpleMailMessage();
			log.info("mailMessage -- > " + mailMessage);
			// Setting up necessary emailRequest
			mailMessage.setFrom(sender);
			mailMessage.setTo(emailRequest.getRecipients());
			log.info("emailRequest.getRecipient() -- > " + emailRequest.getRecipients());
			mailMessage.setCc(emailRequest.getCc());
			log.info("emailRequest.getCc() -- > " + emailRequest.getCc());
			mailMessage.setBcc(emailRequest.getBcc());
			log.info("emailRequest.getBcc() -- > " + emailRequest.getBcc());
			mailMessage.setText(emailRequest.getMsgBody());
			log.info("emailRequest.getMsgBody() -- > " + emailRequest.getMsgBody());
			mailMessage.setSubject(emailRequest.getSubject());
			log.info("emailRequest.getSubject() -- > " + emailRequest.getSubject());

			// Sending the mail
			log.info("After mailMessage -- > " + mailMessage);
			javaMailSender.send(mailMessage);

			log.info("Mail Sent Successfully...");
			return "Mail Sent Successfully...";
		}

		// Catch block to handle the exceptions
		catch (Exception e) {
			log.info("Error while Sending Mail");
			log.info("Exception : " + e.getMessage());
			return "Error while Sending Mail";
		}

	}

}
