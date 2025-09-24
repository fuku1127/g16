package model;

import java.io.Serializable;

public class User implements Serializable{
	private int id;
	private String email;
	private String pass;
	private String name;
	
	public User() {
	}
	
	public User(int id, String email, String pass, String name) {
		super();
		this.id = id;
		this.email = email;
		this.pass = pass;
		this.name = name;
	}
	
	public User(String email, String name, String password) {
		this.email = email;
		this.pass = password;
		this.name = name;
	}

	
	public int getId() {
		return id;
	}

	public String getEmail() {
		return email;
	}

	public String getPass() {
		return pass;
	}

	public String getName() {
		return name;
	}
	
}
