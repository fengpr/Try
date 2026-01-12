package com.tjetc.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tjetc.emtity.Product;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface ProductMapper extends BaseMapper<Product>  {
    /**
     *
     * @param status
     * @param stock
     * @param beginCreateTime
     * @return
     */
    List<Product> selectByStockAndStatusAndCreaTime(
            @Param("status")Integer status,@Param("stock") Integer stock,
            @Param("beginCreateTime") LocalDateTime beginCreateTime,
            @Param("endCreateTime") LocalDateTime endCreateTime,
            @Param("limitIndex") Integer limitIndex,
            @Param("limitNum") Integer limitNum);

    /**
     * 根据ids批量修改商品状态
     *
     * @param ids
     * @param status
     * @return
     */
    int updateStatusByIds(@Param("ids") List<Integer> ids,@Param("status") Integer status);
}
