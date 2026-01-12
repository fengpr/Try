package com.tjetc.common;

import com.tjetc.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ProductScheduled {
    @Autowired
    private ProductService productService;

    @Scheduled(cron="0 36 15 5 8 ?")
    public void releaseProduct(){
        productService.releaseProducts();
    }
}
