package com.meituan.demo.domain;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;
import com.github.pagehelper.PageInfo;
//import com.baomidou.mybatisplus.core.metadata.IPage;

@ApiModel("分页返回结果")
public class PageResult<T> {
    @ApiModelProperty("总记录数")
    private long total;
    @ApiModelProperty("当前页数据列表")
    private List<T> list;
    @ApiModelProperty("页码")
    private int pageNum;
    @ApiModelProperty("每页大小")
    private int pageSize;
    @ApiModelProperty("总页数")
    private int pages;

    // 静态方法快速构建
//    public static <T> PageResult<T> build(pagehelper.PageInfo<T> pageInfo){


//    public static <T> PageResult<T> build(IPage<T> page) {
//        PageResult<T> result = new PageResult<>();
//        result.setList(page.getRecords());
//        result.setTotal(page.getTotal());
//        result.setPageNum((int) page.getCurrent());
//        result.setPageSize((int) page.getSize());
//        result.setPages((int) page.getPages());
//        return result;
//    }


    public static <T> PageResult<T> build(PageInfo<T> pageInfo) {
        PageResult<T> result = new PageResult<>();
        result.setList(pageInfo.getList());
        result.setTotal(pageInfo.getTotal());
        result.setPageNum(pageInfo.getPageNum());
        result.setPageSize(pageInfo.getPageSize());
        result.setPages(pageInfo.getPages());
        return result;
    }
    // getter setter
    public long getTotal() { return total; }
    public void setTotal(long total) { this.total = total; }
    public List<T> getList() { return list; }
    public void setList(List<T> list) { this.list = list; }
    public int getPageNum() { return pageNum; }
    public void setPageNum(int pageNum) { this.pageNum = pageNum; }
    public int getPageSize() { return pageSize; }
    public void setPageSize(int pageSize) { this.pageSize = pageSize; }
    public int getPages() { return pages; }
    public void setPages(int pages) { this.pages = pages; }
}
