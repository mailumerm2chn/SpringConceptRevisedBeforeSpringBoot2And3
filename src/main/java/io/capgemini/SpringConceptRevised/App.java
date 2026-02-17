package io.capgemini.SpringConceptRevised;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
//@ImportResource("classpath:ApplicationContext.xml")
public class App {
	public static void main(String[] args) {
//		SpringApplication.run(App.class, args);

//		ConfigurableApplicationContext configurableApplicationContext = SpringApplication.run(App.class, args);
		ApplicationContext configurableApplicationContext = new ClassPathXmlApplicationContext(
				"ApplicationContext.xml");
		Car car = configurableApplicationContext.getBean(Car.class);
		System.out.println("Hello World!, your car details = " + car.getEngineData());
	}
}
