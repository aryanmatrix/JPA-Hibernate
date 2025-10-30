package com.aryan.jpaTutorial.jpaTuts;

import com.aryan.jpaTutorial.jpaTuts.entities.ProductEntity;
import com.aryan.jpaTutorial.jpaTuts.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

@SpringBootTest
class JpaTutorialApplicationTests {

     @Autowired
    ProductRepository productRepository;



	@Test
	void contextLoads() {
	}

    @Test
    void  testRepository(){
        ProductEntity productEntity =  ProductEntity.builder()
                .sku("nestle1234")
                .title("Nestle chocolate")
                .price(BigDecimal.valueOf(123.45))
                .quantity(12)
                .build();
         ProductEntity  saveProductEntity=productRepository.save(productEntity);
        System.out.println(saveProductEntity);
    }

    @Test
    void  getRepository() {
       // List<ProductEntity> entities = productRepository.findAll();
        //List<ProductEntity> entities = productRepository.findByTitle("Pepsi");
        //List<ProductEntity> entities = productRepository.findByQuantityAndPrice(12 ,BigDecimal.valueOf(123.45));
        List<ProductEntity> entities = productRepository.findByQuantityGreaterThanOrPriceLessThan(12 ,BigDecimal.valueOf(123.45));
        System.out.println(entities);
    }
}
