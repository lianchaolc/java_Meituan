package com.meituan.demo.bean;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/***
 * lianchaolc
 * lianchaolc
 * lianchaolc
 * lianchaolc
 * 15642926631@163.com
 */

/*****
 * swagger 展示的时候json
 *{
 "username": "1",
 "usertel": "1"
 }
 */
@Data
@ApiModel("登录入参")
public class User  implements Serializable{
    public User(String username, String usertel) {
        this.username = username;
        this.usertel = usertel;
    }

    public User() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsertel() {
        return usertel;
    }

    public void setUsertel(String usertel) {
        this.usertel = usertel;
    }

    @ApiModelProperty(value = "用户名", example = "1", required = true)
    private String username;
    @ApiModelProperty(value = "用户手机号", example = "1", required = true)
    private String usertel;
}
