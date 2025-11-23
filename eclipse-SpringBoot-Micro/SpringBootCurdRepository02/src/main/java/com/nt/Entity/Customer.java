package com.nt.Entity;

import org.springframework.context.annotation.Scope;

import ch.qos.logback.core.joran.action.SequenceNumberGeneratorAction;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="CustomerService01")
@Data
@NoArgsConstructor
@AllArgsConstructor
//@RequiredArgsConstructor
//@Scope(scopeName = SequenceNumberGeneratorAction)
public class Customer {
	@Column(name="Customer id")
	@Id
	private Integer cId;
	
	@Column(name="CustomerName")
	private String cName;
	
	@Column(name="CustomerDateils")
	private String cDetails;
	
	@Column(name="CustomerBillAmount")
	private double cBillAmount;
	
//	public Integer getcId() {
//		return cId;
//	}
//	public void setcId(Integer cId) {
//		this.cId = cId;
//	}
//	public String getcName() {
//		return cName;
//	}
//	public void setcName(String cName) {
//		this.cName = cName;
//	}
//	public String getcDetails() {
//		return cDetails;
//	}
//	public void setcDetails(String cDetails) {
//		this.cDetails = cDetails;
//	}
//	public double getcBillAmount() {
//		return cBillAmount;
//	}
//	public void setcBillAmount(double cBillAmount) {
//		this.cBillAmount = cBillAmount;
//	}
}
