package com.meituan.demo.bean.weather;

import lombok.Data;

import java.util.Date;
import java.io.Serializable;
@Data
public class SysUser  implements Serializable{
    private Long id;
    private String username;
    private String usertel; // 对应密码
    private String phone;
    private String status;
    private Date createTime;
    private Date updateTime;
    private String emp1;
    private String emp2;

    // 省略 getter 和 setter 方法（如果你用了 @Data 就不用写）
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getUsertel() { return usertel; }
    public void setUsertel(String usertel) { this.usertel = usertel; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
    public Date getUpdateTime() { return updateTime; }
    public void setUpdateTime(Date updateTime) { this.updateTime = updateTime; }
    public String getEmp1() { return emp1; }
    public void setEmp1(String emp1) { this.emp1 = emp1; }
    public String getEmp2() { return emp2; }
    public void setEmp2(String emp2) { this.emp2 = emp2; }
}
