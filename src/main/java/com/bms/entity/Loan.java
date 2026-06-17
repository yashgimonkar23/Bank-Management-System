package com.bms.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Loan {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String loanType;
	private double amount;
	
	 @ManyToOne
	 @JoinColumn(name = "branch_id")
	 private Branch branch;

	 @ManyToOne
	 @JoinColumn(name = "customer_id")
	 private Customer customer;

	 public int getId() {
		 return id;
	 }

	 public void setId(int id) {
		 this.id = id;
	 }

	 public String getLoanType() {
		 return loanType;
	 }

	 public void setLoanType(String loanType) {
		 this.loanType = loanType;
	 }

	 public double getAmount() {
		 return amount;
	 }

	 public void setAmount(double amount) {
		 this.amount = amount;
	 }

	 public Branch getBranch() {
		 return branch;
	 }

	 public void setBranch(Branch branch) {
		 this.branch = branch;
	 }

	 public Customer getCustomer() {
		 return customer;
	 }

	 public void setCustomer(Customer customer) {
		 this.customer = customer;
	 }

}
