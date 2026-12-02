package com.meituan.demo.server.impl;

import com.meituan.demo.bean.User;
import com.meituan.demo.bean.weather.SysUser;
import com.meituan.demo.mapper.UserLoginMapper;
import com.meituan.demo.server.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserLoginMapper userLoginMapper;

    @Override
    public User findByUsername(User user) {
        if (null == user || user.equals("")) {
            return null;
        }
        System.out.println("!!!!!!!"+user.getUsername());
        User u = userLoginMapper.findByUsernametest(user.getUsername());
        return u;
    }

    @Override
    public boolean addUser(SysUser user) {
        // 1. 默认状态：如果前端没传，默认设为 '0'（正常）
        if (user.getStatus() == null || user.getStatus().isEmpty()) {
            user.setStatus("0");
        }

        // 2. 核心：因为表里 create_time 没有默认值，必须手动赋值
        user.setCreateTime(new Date());
        user.setUpdateTime(new Date());

        // 3. 执行插入
        int rows = userLoginMapper.insertUser(user);
        return rows > 0;
    }

    @Override
    public List<User> getAllUsers() {
        return userLoginMapper.selectAllUsers();
    }
}
