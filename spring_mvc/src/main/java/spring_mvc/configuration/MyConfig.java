package spring_mvc.configuration;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "spring_mvc.controller,spring_mvc.Dao")
public class MyConfig {

}
