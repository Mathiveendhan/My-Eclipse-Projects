package spring_ioc_di;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Petrol implements Fuel{
	public void type() {
		System.out.println("petrol");
	}
}
