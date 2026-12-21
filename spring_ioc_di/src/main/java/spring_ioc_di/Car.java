package spring_ioc_di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {
	
	@Autowired
	Fuel fuel;
	
	void engine() {
		fuel.type();
	}
}
