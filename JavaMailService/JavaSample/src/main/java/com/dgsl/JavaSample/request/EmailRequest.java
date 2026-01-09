package com.dgsl.JavaSample.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@JsonInclude(Include.NON_NULL)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmailRequest {

	// Class data members
	private String [] recipients;
	private String [] cc;
	private String [] bcc;
	private String msgBody;
	private String subject;
	private String [] attachment;
	
}
