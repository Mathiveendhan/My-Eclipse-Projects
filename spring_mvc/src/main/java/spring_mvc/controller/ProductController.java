package spring_mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import spring_mvc.Dao.ProductDao;
import spring_mvc.entity.Product;

@Controller
public class ProductController {

	ProductDao productDao;

	public ProductController(ProductDao productDao) {
		this.productDao = productDao;
	}

	@RequestMapping("/ip")
	@ResponseBody
	public String insertProduct(
			@ModelAttribute Product product) { 
		                                         /*
												 * @ModelAttribute automatically creates and populates the Java object
												 * using browser form data. You don't need to manually create the object
												 * using new Product() in your controller.
												 */
//		System.out.println(product);
//		return "product data inserted";

		return productDao.insertProduct(product);
	}

	@RequestMapping("/dp")
	public void deleteProduct() {
		System.out.println("product data deleted");
	}

}
