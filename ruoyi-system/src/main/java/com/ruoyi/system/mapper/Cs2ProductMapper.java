package com.ruoyi.system.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.system.domain.Cs2Product;

public interface Cs2ProductMapper
{
    public Cs2Product selectCs2ProductById(Long id);

    public List<Cs2Product> selectCs2ProductList(Cs2Product product);

    public int insertCs2Product(Cs2Product product);

    public int updateCs2Product(Cs2Product product);

    public int deleteCs2ProductById(Long id);

    public int deleteCs2ProductByIds(Long[] ids);

    public int updateCs2ProductShop(@Param("id") Long id, @Param("shopId") Long shopId);
}
