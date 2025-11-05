package com.hibernate.hibernate;

import javax.persistence.Cacheable;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
@Cacheable
@Cache(usage=CacheConcurrencyStrategy.READ_ONLY)
public class Student {
	@Id
	private int id;
	
	private String name;
	
	private String studentClass;
	
	private Marks Student_marks;
//	public Marks getStudent_marks() {
//		return Student_marks;
//	}
//	public void setStudent_marks(Marks student_marks) {
//		Student_marks = student_marks;
//	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getStudentClass() {
		return studentClass;
	}
	public void setStudentClass(String studentClass) {
		this.studentClass = studentClass;
	}
	public Marks getStudent_marks() {
	return Student_marks;
}
public void setStudent_marks(Marks student_marks) {
	Student_marks = student_marks;
}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", studentClass=" + studentClass + "]";
	}
	

}
