package spring_mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class ProductController {
	
	@RequestMapping("/ip")
	@ResponseBody
	public String insertProduct() {
		return "product data inserted";
	}
	
	@RequestMapping("/dp")
	public void deleteProduct() {
		System.out.println("product data deleted");
	}
 
}
