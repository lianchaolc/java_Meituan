package com.meituan.demo.bean;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("统一返回结果")
public class Result2<T> {

        @ApiModelProperty("响应码 200成功，500失败")
        private Integer code;
        @ApiModelProperty("提示信息")
        private String msg;
        @ApiModelProperty("返回数据")
        private T data;

        // 成功静态方法
        public static <T> Result2<T> success(T data) {
            Result2<T> result = new Result2<>();
            result.setCode(200);
            result.setMsg("success");
            result.setData(data);
            return result;
        }

        // 失败静态方法
        public static <T> Result2<T> fail(String msg) {
            Result2<T> result = new Result2<>();
            result.setCode(500);
            result.setMsg(msg);
            return result;
        }


    // getter setter
        public Integer getCode() { return code; }
        public void setCode(Integer code) { this.code = code; }
        public String getMsg() { return msg; }
        public void setMsg(String msg) { this.msg = msg; }
        public T getData() { return data; }
        public void setData(T data) { this.data = data; }

}
