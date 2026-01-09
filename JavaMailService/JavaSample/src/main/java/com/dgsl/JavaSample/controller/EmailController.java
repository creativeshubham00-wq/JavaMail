package com.dgsl.JavaSample.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.dgsl.JavaSample.constant.RestMappingConstant;
import com.dgsl.JavaSample.exception.AppException;
import com.dgsl.JavaSample.request.EmailRequest;
import com.dgsl.JavaSample.response.BaseApiResponse;
import com.dgsl.JavaSample.response.ResponseBuilder;
import com.dgsl.JavaSample.service.EmailService;

import jakarta.mail.MessagingException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class EmailController {

	@Autowired
	private EmailService emailService;

	// Sending a simple Email
	@PostMapping(RestMappingConstant.EmailRequestUri.SEND_EMAIL)
	public String sendMail(@RequestBody EmailRequest emailRequest) {
		log.info("Email Controller sendMail");
		String status = emailService.sendSimpleMail(emailRequest);
		log.info("status : " + status);
		return status;
	}

	// Sending email with attachment
	@PostMapping(RestMappingConstant.EmailRequestUri.SEND_EMAIL_WITH_ATTACHMENT)
	public String sendMailWithAttachment(@RequestBody EmailRequest emailRequest) {
		log.info("Email Controller sendMailWithAttachment");
		String status = emailService.sendMailWithAttachment(emailRequest);
		log.info("status : " + status);
		return status;
	}
	
	@PostMapping(RestMappingConstant.EmailRequestUri.SEND_EMAIL_ADD)
	public ResponseEntity<BaseApiResponse> sendMailAdd(@RequestBody EmailRequest emailRequest)
			throws AppException, MessagingException {

		BaseApiResponse baseApiResponse = ResponseBuilder
				.getSuccessResponse(emailService.sendMailAdd(emailRequest));
		return new ResponseEntity<BaseApiResponse>(baseApiResponse, HttpStatus.OK);
	}
}
