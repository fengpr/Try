package com.tjetc.emtity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("shop_product")
public class Product {
    private Integer id;
    private String productName;
    private Integer productTypeId;
    private Integer stock;
    private String imagePath;
    private String videoPath;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    //为查询设置的属性
    private ProductType productType;
}
