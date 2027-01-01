package com.yitan.dailymart.module.porduct.repository;

/**
 * Description
 * 商品仓储接口
 * Author tanyi
 * Date 2026/12/31
 * Version 1.0
 **/
public interface ProductRepository {


    Product getProductBySpuId(Long spuId);
}
