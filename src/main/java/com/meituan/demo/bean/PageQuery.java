package com.meituan.demo.bean;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("分页查询参数")
public class PageQuery {
    @ApiModelProperty(value = "页码，从1开始", example = "1")
//    @Min(value = 1, message = "页码不能小于1")
    private Integer pageNum = 1;

    @ApiModelProperty(value = "每页条数", example = "10")
//    @Min(value = 1, message = "每页条数不能小于1")
    private Integer pageSize = 10;

    // getter setter
    public Integer getPageNum() {
        return pageNum;
    }
    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }
    public Integer getPageSize() {
        return pageSize;
    }
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
}

