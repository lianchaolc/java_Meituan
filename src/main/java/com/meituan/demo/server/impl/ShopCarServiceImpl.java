package com.meituan.demo.server.impl;


import com.meituan.demo.bean.MeiTuan_ShopCar_Bean;
import com.meituan.demo.mapper.MeiTuan_ShopCarMapepr;
import com.meituan.demo.server.ShopCarService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;

@Service
public class ShopCarServiceImpl implements ShopCarService {

    @Resource
    private MeiTuan_ShopCarMapepr shopCarMapper;

    @Override
    public List<MeiTuan_ShopCar_Bean> selectShopCarList() {
        return shopCarMapper.selectShopCarList();
    }
}
