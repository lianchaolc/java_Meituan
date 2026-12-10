package com.meituan.demo.mapper;

import com.meituan.demo.bean.User;
import com.meituan.demo.bean.weather.SysUser;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserLoginMapper {
    // @Select("select * from userinfobyweb where username=username")
    // #User findByUsernametest(@Param("username") String username);//  查询所有

    @Select("select * from userinfobyweb where username=#{username}")
    User findByUsernametest(@Param("username") String username);

    // 新增用户
    @Insert("INSERT INTO userinfobyweb (username, usertel, phone, status, create_time, update_time) " +
            "VALUES (#{username}, #{usertel}, #{phone}, #{status}, #{createTime}, #{updateTime})")
    int insertUser(User user);

    int insertUser(SysUser user);


    // 🚨 新增：查询所有用户
    @Select("SELECT id, username, usertel, phone, status, create_time as createTime, update_time as updateTime FROM userinfobyweb")
    List<User> selectAllUsers();

    @Delete("DELETE FROM userinfobyweb WHERE  username=#{username}")
    int deleteByUsername(String username);
}
