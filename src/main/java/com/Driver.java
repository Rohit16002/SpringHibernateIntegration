package com;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

class Driver{
	public static void main(String[] args) {
		ApplicationContext ioc = new AnnotationConfigApplicationContext(DemoConfiguration.class);

		// Let Spring create the Product instance
		Product p = ioc.getBean(Product.class);
	
		ProductDao pd = ioc.getBean(ProductDao.class);
		pd.saveProduct(p);
	}
	
}