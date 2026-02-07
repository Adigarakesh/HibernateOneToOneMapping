package com.kodnest.onetoone;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int sid;
	String sname;
	int smarks;
	int sage;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "aid",referencedColumnName ="addrid")
	Adress adrss;
	
	public Student() {
		// TODO Auto-generated constructor stub
	}

	public Student(int sid, String sname, int smarks, int sage, Adress adrss) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.smarks = smarks;
		this.sage = sage;
		this.adrss = adrss;
	}

	public Student(String sname, int smarks, int sage, Adress adrss) {
		super();
		this.sname = sname;
		this.smarks = smarks;
		this.sage = sage;
		this.adrss = adrss;
	}

	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public String getSname() {
		return sname;
	}

	public void setSname(String sname) {
		this.sname = sname;
	}

	public int getSmarks() {
		return smarks;
	}

	public void setSmarks(int smarks) {
		this.smarks = smarks;
	}

	public int getSage() {
		return sage;
	}

	public void setSage(int sage) {
		this.sage = sage;
	}

	public Adress getAdrss() {
		return adrss;
	}

	public void setAdrss(Adress adrss) {
		this.adrss = adrss;
	}
	
	

}
