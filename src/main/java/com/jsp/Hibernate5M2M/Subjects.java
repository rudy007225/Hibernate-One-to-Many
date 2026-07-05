package com.jsp.Hibernate5M2M;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

@Entity
public class Subjects {
	
	@Id
	private int subID;
	private String subjectName;
	
	@OneToMany(mappedBy = "subjects")
	private List<Students> sList = new ArrayList<Students>();
	
	public List<Students> getsList() {
		return sList;
	}
	public void setsList(List<Students> sList) {
		this.sList = sList;
	}
	public int getSubID() {
		return subID;
	}
	public void setSubID(int subID) {
		this.subID = subID;
	}
	public String getSubjectName() {
		return subjectName;
	}
	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}

	@Override
	public String toString() {
		return "Subjects [subID=" + subID + ", subjectName=" + subjectName  + "]";
	}
	
}
