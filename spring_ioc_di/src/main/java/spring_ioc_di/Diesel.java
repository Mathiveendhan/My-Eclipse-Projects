package spring_ioc_di;

import org.springframework.stereotype.Component;

@Component
public class Diesel implements Fuel{
	public void type() {
		System.out.println("diesel");
	}
}
