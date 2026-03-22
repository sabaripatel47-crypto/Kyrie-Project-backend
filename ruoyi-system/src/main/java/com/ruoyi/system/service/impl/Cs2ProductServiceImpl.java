package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.system.domain.Cs2Product;
import com.ruoyi.system.domain.Cs2Shop;
import com.ruoyi.system.mapper.Cs2ProductMapper;
import com.ruoyi.system.mapper.Cs2ShopMapper;
import com.ruoyi.system.service.ICs2ProductService;

@Service
public class Cs2ProductServiceImpl implements ICs2ProductService
{
    @Autowired
    private Cs2ProductMapper productMapper;

    @Autowired
    private Cs2ShopMapper shopMapper;

    @Override
    public Cs2Product selectCs2ProductById(Long id)
    {
        return productMapper.selectCs2ProductById(id);
    }

    @Override
    public List<Cs2Product> selectCs2ProductList(Cs2Product product)
    {
        return productMapper.selectCs2ProductList(product);
    }

    @Override
    public int insertCs2Product(Cs2Product product)
    {
        if (product.getShopId() != null && product.getShopId() != 0)
        {
            Cs2Shop shop = shopMapper.selectCs2ShopById(product.getShopId());
            if (shop == null)
            {
                throw new ServiceException("店铺不存在");
            }
        }
        return productMapper.insertCs2Product(product);
    }

    @Override
    public int updateCs2Product(Cs2Product product)
    {
        if (product.getId() == null)
        {
            throw new ServiceException("商品ID不能为空");
        }

        Cs2Product db = productMapper.selectCs2ProductById(product.getId());
        if (db == null)
        {
            throw new ServiceException("商品不存在");
        }

        if (product.getShopId() != null && product.getShopId() != 0)
        {
            Cs2Shop shop = shopMapper.selectCs2ShopById(product.getShopId());
            if (shop == null)
            {
                throw new ServiceException("店铺不存在");
            }
        }

        return productMapper.updateCs2Product(product);
    }

    @Override
    public int deleteCs2ProductByIds(Long[] ids)
    {
        return productMapper.deleteCs2ProductByIds(ids);
    }

    @Override
    public int deleteCs2ProductById(Long id)
    {
        return productMapper.deleteCs2ProductById(id);
    }

    @Override
    public int updateCs2ProductShop(Long id, Long shopId)
    {
        if (id == null)
        {
            throw new ServiceException("商品ID不能为空");
        }
        if (shopId == null || shopId == 0)
        {
            throw new ServiceException("店铺ID不能为空");
        }

        Cs2Product db = productMapper.selectCs2ProductById(id);
        if (db == null)
        {
            throw new ServiceException("商品不存在");
        }

        Cs2Shop shop = shopMapper.selectCs2ShopById(shopId);
        if (shop == null)
        {
            throw new ServiceException("店铺不存在");
        }

        return productMapper.updateCs2ProductShop(id, shopId);
    }
}
