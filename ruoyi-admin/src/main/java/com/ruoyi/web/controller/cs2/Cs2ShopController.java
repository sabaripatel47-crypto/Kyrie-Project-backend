package com.ruoyi.web.controller.cs2;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.system.domain.Cs2Shop;
import com.ruoyi.system.service.ICs2ShopService;

@RestController
@RequestMapping("/cs2/shop")
public class Cs2ShopController extends BaseController
{
    @Autowired
    private ICs2ShopService shopService;

    @PreAuthorize("@ss.hasPermi('cs2:shop:list')")
    @GetMapping("/list")
    public TableDataInfo list(Cs2Shop shop)
    {
        startPage();
        List<Cs2Shop> list = shopService.selectCs2ShopList(shop);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('cs2:shop:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(shopService.selectCs2ShopById(id));
    }

    @PreAuthorize("@ss.hasPermi('cs2:shop:list')")
    @GetMapping("/options")
    public AjaxResult options(Cs2Shop shop)
    {
        List<Cs2Shop> list = shopService.selectCs2ShopList(shop);
        return success(list);
    }
}
