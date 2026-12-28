package com.example.shop.product;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ProductMapper extends BaseMapper<Product> {

    @Select("""
            SELECT id, name, category, price, image
            FROM product
            ORDER BY id
            LIMIT #{size} OFFSET #{offset}
            """)
    List<Product> selectPageItems(@Param("offset") long offset, @Param("size") int size);
}
