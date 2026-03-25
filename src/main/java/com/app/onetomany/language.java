package com.app.onetomany;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class language {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int lid;
	
	private String langname;
	
	@OneToMany(mappedBy = "language")
	private List<framework> frameworks= new ArrayList<framework>();

	public List<framework> getFrameworks() {
		return frameworks;
	}

	public void setFrameworks(List<framework> frameworks) {
		this.frameworks = frameworks;
	}

	public int getLid() {
		return lid;
	}

	public void setLid(int lid) {
		this.lid = lid;
	}

	public String getLangname() {
		return langname;
	}

	public void setLangname(String langname) {
		this.langname = langname;
	}
	
	@Override
	public String toString() {
		return "language [lid=" + lid + ", langname=" + langname + "]";
	}
	
	
}
