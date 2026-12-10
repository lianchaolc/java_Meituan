package com.meituan.demo.task;


import com.meituan.demo.server.UserService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class TestTask {
    // 读取配置
    //@Value("${task.check-user-count.enable:true}") 读取rbq的配置
    private boolean taskEnable;
    @Resource
    private UserService userService; // 你现有的 Service

    // cron 表达式：每隔 10 秒执行一次
    @Scheduled(cron = "0/10 * * * * ?")
    public void checkUserCount() {
        if (!taskEnable) {
            return;
        }
        // 调用你之前写好的查询所有用户的方法
        int count = userService.getAllUsers().size();
        System.out.println("【定时任务触发】当前系统共有用户数：" + count);
    }
}
