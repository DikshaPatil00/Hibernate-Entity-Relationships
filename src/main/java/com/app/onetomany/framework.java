package com.app.onetomany;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;


@Entity
public class framework {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	public int fid;
	
	private String fname;
	
	@ManyToOne
	private language language;

	public language getLanguage() {
		return language;
	}

	public void setLanguage(language language) {
		this.language = language;
	}

	public int getFid() {
		return fid;
	}

	public void setFid(int fid) {
		this.fid = fid;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	@Override
	public String toString() {
		return "framework [fid=" + fid + ", fname=" + fname + "]";
	}
	
}

