package com.tjetc;

import com.tjetc.dao.ProductMapper;
import com.tjetc.emtity.Product;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@SpringBootTest
@Slf4j
public class MyTest2 {
    @Autowired
    private ProductMapper productMapper;

    @Test
    public void testselectByStockAndStatusAndCreaTime(){
        Integer stock=0;
        Integer status=0;
        LocalDate beginLocalDate = LocalDate.now().minusMonths(1);
        LocalDateTime beginCreateTime = LocalDateTime.parse(beginLocalDate.toString()+"T00:00:00");
        LocalDate endLocalDate=LocalDate.now().minusDays(1);
        LocalDateTime endCreateTime = LocalDateTime.parse(endLocalDate.toString()+"T23:59:59");
        List<Product> products =productMapper.selectByStockAndStatusAndCreaTime(stock,status,beginCreateTime,endCreateTime,0,2);
        log.info("products: {}",products);
    }

    @Test
    public void testUpdateStatuesByIds(){
        List<Integer> ids = Arrays.asList(1,2);
        Integer status=2;
        int affectedRows=productMapper.updateStatusByIds(ids,status);
        log.info("affectedRows: {}",affectedRows);
    }
}
