package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.domain.Cs2Shop;
import com.ruoyi.system.mapper.Cs2ShopMapper;
import com.ruoyi.system.service.ICs2ShopService;

@Service
public class Cs2ShopServiceImpl implements ICs2ShopService
{
    @Autowired
    private Cs2ShopMapper shopMapper;

    @Override
    public List<Cs2Shop> selectCs2ShopList(Cs2Shop shop)
    {
        return shopMapper.selectCs2ShopList(shop);
    }

    @Override
    public Cs2Shop selectCs2ShopById(Long id)
    {
        return shopMapper.selectCs2ShopById(id);
    }
}
