/*
 * DailyMart
 */

package com.yitan.dailymart.module.product.infrastructure.repository;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.yitan.dailymart.module.product.domain.aggregate.Product;
import com.yitan.dailymart.module.product.domain.repository.ProductRepository;
import com.yitan.dailymart.module.product.domain.valueobject.ProductId;
import com.yitan.dailymart.module.product.infrastructure.dao.converter.ProductBrandConverter;
import com.yitan.dailymart.module.product.infrastructure.dao.converter.ProductCategoryConverter;
import com.yitan.dailymart.module.product.infrastructure.dao.converter.ProductSkuConverter;
import com.yitan.dailymart.module.product.infrastructure.dao.converter.ProductSpuConverter;
import com.yitan.dailymart.module.product.infrastructure.dao.mapper.ProductBrandMapper;
import com.yitan.dailymart.module.product.infrastructure.dao.mapper.ProductCategoryMapper;
import com.yitan.dailymart.module.product.infrastructure.dao.mapper.ProductSkuMapper;
import com.yitan.dailymart.module.product.infrastructure.dao.mapper.ProductSpuMapper;
import com.yitan.dailymart.module.product.infrastructure.dao.entity.ProductBrandDO;
import com.yitan.dailymart.module.product.infrastructure.dao.entity.ProductCategoryDO;
import com.yitan.dailymart.module.product.infrastructure.dao.entity.ProductSkuDO;
import com.yitan.dailymart.module.product.infrastructure.dao.entity.ProductSpuDO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Description
 * 商品领域仓储实现类
 * Author
 * Date 2027/1/1
 * Version 1.0
 **/
@Repository
@RequiredArgsConstructor
public class ProductRepositoryImpl implements ProductRepository {
    private final ProductSpuMapper productSpuMapper;
    private final ProductBrandMapper productBrandMapper;
    private final ProductCategoryMapper productCategoryMapper;
    private final ProductSkuMapper productSkuMapper;

    private final ProductSpuConverter productSpuConverter;
    private final ProductBrandConverter productBrandConverter;
    private final ProductCategoryConverter productCategoryConverter;
    private final ProductSkuConverter productSkuConverter;

    /**
     * 根据 spuId 获取商品信息
     *
     * @param spuId spuId
     * @return 商品信息
     */
    @Override
    public Product getProductBySpuId(Long spuId) {
        /**
         * 第一版方案，串行查询。
         * */
        // 1. 查询商品 SPU 信息
        ProductSpuDO productSpuDO = productSpuMapper.selectById(spuId);

        // 2. 查询商品品牌信息
        ProductBrandDO productBrandDO = productBrandMapper.selectById(productSpuDO.getBrandId());

        // 3. 查询商品分类信息
        ProductCategoryDO productCategoryDO = productCategoryMapper.selectById(productSpuDO.getCategoryId());

        // 4. 查询商品 SKU 列表
        List<ProductSkuDO> productSkuDOS = productSkuMapper.selectList(Wrappers.lambdaQuery(ProductSkuDO.class).eq(ProductSkuDO::getProductId, spuId));

        // 5. 组装商品聚合根
        return Product.builder().id(new ProductId(spuId)).productSpu(productSpuConverter.fromData(productSpuDO)).productBrand(productBrandConverter.fromData(productBrandDO))
                .productCategory(productCategoryConverter.fromData(productCategoryDO)).productSkus(productSkuConverter.fromDataList(productSkuDOS)).build();
    }
}
