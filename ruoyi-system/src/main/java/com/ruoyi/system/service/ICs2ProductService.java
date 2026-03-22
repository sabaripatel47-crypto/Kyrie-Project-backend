package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.Cs2Product;

public interface ICs2ProductService
{
    public Cs2Product selectCs2ProductById(Long id);

    public List<Cs2Product> selectCs2ProductList(Cs2Product product);

    public int insertCs2Product(Cs2Product product);

    public int updateCs2Product(Cs2Product product);

    public int deleteCs2ProductByIds(Long[] ids);

    public int deleteCs2ProductById(Long id);

    public int updateCs2ProductShop(Long id, Long shopId);
}
