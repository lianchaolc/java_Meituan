package com.meituan.demo.server.impl;

import com.meituan.demo.bean.User;
import com.meituan.demo.bean.weather.SysUser;
import com.meituan.demo.mapper.UserLoginMapper;
import com.meituan.demo.server.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserLoginMapper userLoginMapper;
    @Autowired
    private RabbitTemplate rabbitTemplate; // 注入 MQ 发送工具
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

        if(rows>0){

        //rabbitTemplate.convertAndSend("user_add_queue", "新增用户：" + user.getUsername());
        }
        System.out.println("【主流程】用户已保存，消息已发送到MQ！");
        return rows > 0;
    }

    @Override
    public List<User> getAllUsers() {
        return userLoginMapper.selectAllUsers();
    }

    @Override
    public boolean deleteById(String username) {
        int rows = userLoginMapper.deleteByUsername(username);
        return rows > 0;
    }
}
