package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.Cs2Shop;

public interface Cs2ShopMapper
{
    public Cs2Shop selectCs2ShopById(Long id);

    public List<Cs2Shop> selectCs2ShopList(Cs2Shop shop);
}
