package com.meituan.demo.server;

import com.meituan.demo.bean.MeiTuan_ShopCar_Bean;
import java.util.List;

public interface ShopCarService {
    List<MeiTuan_ShopCar_Bean> selectShopCarList();
}
