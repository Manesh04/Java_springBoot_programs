package com.example.annotations_practical;

import com.example.annotations_practical.services.CategoryService;
import com.example.annotations_practical.services.ProductService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class AnnotationsPracticalApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(AnnotationsPracticalApplication.class, args);

		ProductService productServiceBean = container.getBean(ProductService.class);

		System.out.println(productServiceBean);

		productServiceBean.createProduct();

		CategoryService categoryServiceBean = container.getBean(CategoryService.class);

		System.out.println(categoryServiceBean);

//		This used for @Autowired example
		categoryServiceBean.getProductService().createProduct();

		categoryServiceBean.getCartService().addToCart();

	}

}
