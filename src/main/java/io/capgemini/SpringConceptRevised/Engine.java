package io.capgemini.SpringConceptRevised;

import org.springframework.stereotype.Component;

public class Engine {
	String name = "1.5ltr Vtech Engine";

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}
