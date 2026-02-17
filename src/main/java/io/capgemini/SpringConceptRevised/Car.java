package io.capgemini.SpringConceptRevised;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

public class Car {

	Engine engine;

	public String getEngineData() {
		return engine.name;
	}

	public void setEngine(Engine engine) {
		this.engine = engine;
	}

}
