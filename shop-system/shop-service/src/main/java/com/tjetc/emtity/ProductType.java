package com.tjetc.emtity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("shop_product_type")
public class ProductType {
    private Integer id;
    private  String typeName;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
