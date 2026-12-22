package com.meituan.demo.controller;

//import com.github.pagehelper.PageHelper;
//import com.github.pagehelper.PageInfo;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.meituan.demo.bean.MeiTuan_ShopCar_Bean;
import com.meituan.demo.bean.PageQuery;
import com.meituan.demo.bean.Result2;
import com.meituan.demo.domain.PageResult;
import com.meituan.demo.server.ShopCarService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/shop-car")
@Api(tags = "购物车模块")
public class ShopCarController {

    @Resource
    private ShopCarService shopCarService;

    @GetMapping
    @ApiOperation("分页查询登录用户购物车列表")
    public Result2<PageResult<MeiTuan_ShopCar_Bean>> getMeiTuanShopCarPage(PageQuery pageQuery) {
        // 开启分页
        PageHelper.startPage(pageQuery.getPageNum(), pageQuery.getPageSize());
        // 查询购物车数据（无参list查询，mapper查询）
        List<MeiTuan_ShopCar_Bean> list = shopCarService.selectShopCarList();
        // 包装分页信息
        PageInfo<MeiTuan_ShopCar_Bean> pageInfo = new PageInfo<>(list);
        PageResult<MeiTuan_ShopCar_Bean> pageResult = PageResult.build(pageInfo);
        return Result2.success(pageResult);
    }
}
