package com.hibernate.hibernate;

import jakarta.persistence.Embeddable;

@Embeddable
public class Marks {
	private double engmarks;
	private double compmarks;
	private double mathmarks;
	public double getEngmarks() {
		return engmarks;
	}
	public void setEngmarks(double engmarks) {
		this.engmarks = engmarks;
	}
	public double getCompmarks() {
		return compmarks;
	}
	public void setCompmarks(double compmarks) {
		this.compmarks = compmarks;
	}
	public double getMathmarks() {
		return mathmarks;
	}
	public void setMathmarks(double mathmarks) {
		this.mathmarks = mathmarks;
	}

}
