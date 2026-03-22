package com.ruoyi.web.controller.cs2;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.Cs2Product;
import com.ruoyi.system.service.ICs2ProductService;

@RestController
@RequestMapping("/cs2/product")
public class Cs2ProductController extends BaseController
{
    @Autowired
    private ICs2ProductService productService;

    @PreAuthorize("@ss.hasPermi('cs2:product:list')")
    @GetMapping("/list")
    public TableDataInfo list(Cs2Product product)
    {
        startPage();
        List<Cs2Product> list = productService.selectCs2ProductList(product);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('cs2:product:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(productService.selectCs2ProductById(id));
    }

    @PreAuthorize("@ss.hasPermi('cs2:product:add')")
    @Log(title = "CS2商品", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody Cs2Product product)
    {
        return toAjax(productService.insertCs2Product(product));
    }

    @PreAuthorize("@ss.hasPermi('cs2:product:edit')")
    @Log(title = "CS2商品", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody Cs2Product product)
    {
        return toAjax(productService.updateCs2Product(product));
    }

    @PreAuthorize("@ss.hasPermi('cs2:product:remove')")
    @Log(title = "CS2商品", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(productService.deleteCs2ProductByIds(ids));
    }

    @PreAuthorize("@ss.hasPermi('cs2:product:edit')")
    @Log(title = "CS2商品", businessType = BusinessType.UPDATE)
    @PutMapping("/changeShop")
    public AjaxResult changeShop(@RequestBody Cs2Product product)
    {
        return toAjax(productService.updateCs2ProductShop(product.getId(), product.getShopId()));
    }
}
