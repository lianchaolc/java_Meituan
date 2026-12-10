package com.meituan.demo.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.meituan.demo.bean.User;
import com.meituan.demo.bean.weather.SysUser;
import com.meituan.demo.server.LoginByTokenService;
import com.meituan.demo.server.UserService;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.alibaba.fastjson.JSON;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.alibaba.fastjson.JSONObject;
/***
 *
 * 登陆通过token
 *
 * https://www.jianshu.com/p/55851d4c555a
 */

@RestController
@RequestMapping("api")
public class LoginByTokenController {
    @Autowired
    private LoginByTokenService tokenService;
    @Autowired
    private UserService userService;
//    @Autowired
//    TokenService tokenService;

    @ApiImplicitParams({
//            @ApiImplicitParam(name = "user", value = "手机号码", dataType = "int", paramType = "query", example = "13802780104", required = true),
//            @ApiImplicitParam(name = "pw", value = "登录账号", dataType = "int", paramType = "query", example = "lihailin9073", required = true),


//            ————————————————
//            版权声明：本文为CSDN博主「巅峰键盘侠」的原创文章，遵循CC 4.0 BY-SA版权协议，转载请附上原文出处链接及本声明。
//            原文链接：https://blog.csdn.net/lihailin9073/article/details/97897376
    })
    public String ReturnToken() {
        String stuser = "w";
        String pw = "1";
        String token = tokenService.getToken(stuser, pw);
        return token;
    }

    @ApiOperation(value = "登录接口")
    @RequestMapping(value = "/login", method = RequestMethod.POST)
    @ResponseBody
    @ApiImplicitParam(name = "requestMap", value = "登录json", required = true, paramType = "body",
            dataTypeClass = Map.class, example = "{\"username\":\"1\",\"usertel\":\"1\"}")
    public Object login(@RequestBody Map<String, String> requestMap) { // 👈 改成 Map
        JSONObject jsonObject = new JSONObject();

        // 直接从 Map 里取值，Spring 转 Map 是绝对不会出错的！
        String username = requestMap.get("username");
        String usertel = requestMap.get("usertel");

        System.out.println("============== 终极测试 ==============");
        System.out.println("拿到的 username: " + username);
        System.out.println("拿到的 usertel: " + usertel);

        // 手动组装成 User 对象去查数据库
        User user = new User();
        user.setUsername(username);
        user.setUsertel(usertel);

        // 接下来正常走你的业务逻辑
        User userForBase = userService.findByUsername(user);

        if (userForBase == null) {
            jsonObject.put("message", "登录失败,用户不存在");
            return jsonObject;
        }

        if (!userForBase.getUsertel().equals(user.getUsertel())) {
            jsonObject.put("message", "登录失败,密码错误");
            return jsonObject;
        }

        String token = tokenService.getToken(userForBase.getUsername(), userForBase.getUsertel());
        jsonObject.put("token", token);
        jsonObject.put("user", userForBase);
        return jsonObject;
    }

    @ApiOperation(value = "验证接口")
    @GetMapping("/getMessage")
    public Object getMessage() {
        System.out.println("要验证的数据");

        JSONObject result = new JSONObject();
        result.put("code", 200);
        result.put("message", "你已通过验证"); // 中文放 JSON 里，绝对不会乱码
        result.put("data", "验证成功");

        return result;
    }

//Error:java: source level should be comprised in between '1.3' and '1.9' (or '5', '5.0', ..., '9' or '9.0'): 10

/**
 * 新增系统用户
 * */

@PostMapping("/add")
public Object addUser(@RequestBody SysUser sysuser) {
    JSONObject result = new JSONObject();

    // 简单校验一下必填项
    if (sysuser.getUsername() == null || sysuser.getUsertel() == null) {
        result.put("code", 400);
        result.put("message", "用户名和密码不能为空");
        return result;
    }

    try {
        boolean success = userService.addUser(sysuser);
        if (success) {
            result.put("code", 200);
            result.put("message", "新增用户成功");
        } else {
            result.put("code", 500);
            result.put("message", "新增失败");
        }
    } catch (Exception e) {
        e.printStackTrace();
        // 如果用户名重复，会触发唯一索引异常，这里捕获一下
        result.put("code", 500);
        result.put("message", "新增失败：用户名已存在或系统异常");
    }
    return result;
}



    // 🚨 查询所有用户接口
    @GetMapping("/list")
    public Map<String, Object> list() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<User> users = userService.getAllUsers();
            result.put("code", 200);
            result.put("message", "查询成功");
            result.put("data", users); // 把查到的用户列表放在 data 里
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "查询失败：" + e.getMessage());
        }
        return result;
    }

    //删除

    // 删除用户，按id删除
    // 删除接口，适配 userinfobyweb，id 是 BigInt
    @DeleteMapping("/delete")
    public Object deleteUser(@RequestBody String jsonStr) {
        JSONObject result = new JSONObject();
        System.out.println("【收到的dto】：" + jsonStr);
        System.out.println("【username 值】：" + jsonStr);
        if (jsonStr == null) {
            result.put("code", 400);
            result.put("message", "用户id不能为空");
            return result;
        }
        // 解析 json
        JSONObject obj = JSON.parseObject(jsonStr);
        String idStr = obj.getString("username");
        if (idStr == null) {
            result.put("code", 400);
            result.put("message", "用户id不能为空");
            return result;
        }
        try {
            boolean success = userService.deleteById(idStr);
            if (success) {
                result.put("code", 200);
                result.put("message", "删除成功");
            } else {
                result.put("code", 400);
                result.put("message", "删除失败，该用户不存在");
            }
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "删除失败：系统异常");
        }
        return result;
    }


}