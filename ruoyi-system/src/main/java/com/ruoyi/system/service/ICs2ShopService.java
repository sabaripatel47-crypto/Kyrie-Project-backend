package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.Cs2Shop;

public interface ICs2ShopService
{
    public List<Cs2Shop> selectCs2ShopList(Cs2Shop shop);

    public Cs2Shop selectCs2ShopById(Long id);
}
