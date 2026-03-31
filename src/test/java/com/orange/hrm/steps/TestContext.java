package com.orange.hrm.steps;

import java.util.HashMap;

public class TestContext {

	private HashMap<String, Object> contextMap;
	
	public TestContext()
	{
		contextMap = new HashMap<String, Object>();
	}
	
	public void set(String key, String value)
	{
		contextMap.put(key, value);
	}
	
	public Object get(String key)
	{
		return contextMap.get(key);
	}
	
	



	private String id;

	private String firstname;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

}
