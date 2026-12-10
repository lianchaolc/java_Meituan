package com.meituan.demo.listener;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class UserMessageConsumer {
    // 只要队列里有消息，就会自动触发这个方法
    @RabbitListener(queues = "user_add_queue")
    public void receiveMessage(String message) {
        System.out.println("【消费者】收到消息：" + message + "，开始模拟发邮件...");
        try {
            Thread.sleep(2000); // 模拟耗时操作
            System.out.println("【消费者】邮件发送完毕！");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}