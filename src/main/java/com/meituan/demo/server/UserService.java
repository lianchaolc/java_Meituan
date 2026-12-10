package com.meituan.demo.server;

import com.meituan.demo.bean.MeiTuan_ShopCar_Bean;
import com.meituan.demo.bean.User;
import com.meituan.demo.bean.weather.SysUser;

import java.util.List;

public interface UserService {


    public  User findByUsername(User user);
//    public int inserlist(List<MeiTuan_ShopCar_Bean> departments);

    boolean addUser(SysUser user);
    // 查询所有用户
    List<User> getAllUsers();

    /// 删除
    boolean deleteById(String  username);
}

