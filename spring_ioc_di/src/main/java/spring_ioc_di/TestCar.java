package spring_ioc_di;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class TestCar {
	public static void main(String[] args) {
		ApplicationContext ac=new AnnotationConfigApplicationContext(MyConfig.class);      //Spring Context » 7.1.0 we have to add this dependency in pom.xml file
		Car c=ac.getBean(Car.class);
		c.engine();
	}

}
