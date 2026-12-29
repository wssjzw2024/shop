package com.example.shop.product;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ProductMapper extends BaseMapper<Product> {

    @Select("""
            SELECT p.id, p.name, p.category_id AS categoryId, c.name AS category, p.price, p.image
            FROM product p
            JOIN category c ON c.id = p.category_id
            WHERE (#{keyword} = '' OR p.name LIKE CONCAT('%', #{keyword}, '%'))
              AND (#{categoryId,jdbcType=BIGINT} IS NULL OR p.category_id = #{categoryId,jdbcType=BIGINT})
            ORDER BY p.id
            LIMIT #{size} OFFSET #{offset}
            """)
    List<Product> selectPageItems(
            @Param("offset") long offset,
            @Param("size") int size,
            @Param("keyword") String keyword,
            @Param("categoryId") Long categoryId
    );

    @Select("""
            SELECT p.id, p.name, p.category_id AS categoryId, c.name AS category, p.price, p.image
            FROM product p
            JOIN category c ON c.id = p.category_id
            ORDER BY p.id
            """)
    List<Product> selectAllWithCategory();

    @Select("""
            SELECT p.id, p.name, p.category_id AS categoryId, c.name AS category, p.price, p.image
            FROM product p
            JOIN category c ON c.id = p.category_id
            WHERE p.id = #{id}
            """)
    Product selectByIdWithCategory(@Param("id") long id);

    @Select("""
            SELECT COUNT(*)
            FROM product p
            WHERE (#{keyword} = '' OR p.name LIKE CONCAT('%', #{keyword}, '%'))
              AND (#{categoryId,jdbcType=BIGINT} IS NULL OR p.category_id = #{categoryId,jdbcType=BIGINT})
            """)
    long countFiltered(@Param("keyword") String keyword, @Param("categoryId") Long categoryId);

}
