package com.tjetc;

import com.tjetc.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MyTest3 {
    @Autowired
    private ProductService productService;

    @Test
    public void testReleaseProducts(){
        productService.releaseProducts();
    }
}
