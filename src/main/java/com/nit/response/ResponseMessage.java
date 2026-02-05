package com.nit.response;

import java.util.List;

import com.nit.entity.Customer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ResponseMessage {

	private Integer statusCode;
	private String status;
	private String msg;
	private Customer cust;
	private List<?> list;
	public ResponseMessage(Integer statusCode, String status, String msg) {
		super();
		this.statusCode = statusCode;
		this.status = status;
		this.msg = msg;
	}
	public ResponseMessage(Integer statusCode, String status, String msg, Customer cust) {
		super();
		this.statusCode = statusCode;
		this.status = status;
		this.msg = msg;
		this.cust = cust;
	}
	public ResponseMessage(Integer statusCode, String status, String msg, List<?> list) {
		super();
		this.statusCode = statusCode;
		this.status = status;
		this.msg = msg;
		this.list = list;
	}
	
}
