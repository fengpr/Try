package com.tjetc.service.impl;

import com.github.pagehelper.PageHelper;
import com.tjetc.dao.ProductMapper;
import com.tjetc.emtity.Product;
import com.tjetc.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductMapper productMapper;

    @Override
    public void releaseProducts() {
        //页码
        Integer pageNum=1;
        //每页数量
        Integer pageSize=2;
        //商品跟更新前的状态
        Integer oldStatus=0;
        //商品更新后的状态
        Integer newStatus=2;
        //库存量，商品数量下限值，小于等于这个数值就不会被上架
        Integer stock = 0;
        LocalDate beginLocalDate = LocalDate.now().minusMonths(1);
        //创建商品的开始时间
        LocalDateTime beginCreateTime = LocalDateTime.parse(beginLocalDate.toString()+"T00:00:00");
        LocalDate endLocalDate=LocalDate.now().minusDays(1);
        //创建商品的结束时间（在开始和结束之间的时间才会被上架）
        LocalDateTime endCreateTime = LocalDateTime.parse(endLocalDate.toString()+"T23:59:59");

        //打印
        log.info("商品上架开始，开始时间：{}",LocalDateTime.now());
        //循环
        Boolean bl=true;
        while(bl){
            //分页查询一个月以内的新增商品 未上架
            //PageHelper.startPage(pageNum,pageSize);
            Integer limitIndex=(pageNum-1)*pageSize;
            Integer limitSize=pageSize;
            List<Product> products= productMapper.
                    selectByStockAndStatusAndCreaTime(oldStatus,stock,beginCreateTime,endCreateTime,limitIndex,limitSize);
            if(products!=null && products.size()>0){
                List<Integer> ids=new ArrayList<>();
                //批量上架商品
                for(Product product:products){
                    ids.add(product.getId());
                }
                int affectedRows=productMapper.updateStatusByIds(ids,newStatus);
                //打印日志
                log.info("要上架的商品的数量： {}，具体的ids: {}",ids.size(),ids);
                if(ids.size()!=affectedRows){
                    log.warn("上架成功的商品数量为：{}",affectedRows);
                }else{
                    log.warn("上架成功的商品数量为：{}",affectedRows);
                }
            }else{
                bl=false;
            }
            //打印
            log.info("商品上架结束，结束时间：{}",LocalDateTime.now());

        }

        //上述两部循环操作， 直到分页查询出来的商品为空集  说明上架完成

    }
}
