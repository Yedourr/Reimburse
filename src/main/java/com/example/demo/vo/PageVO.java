package com.example.demo.vo;

import lombok.Data;
import java.util.List;

@Data
public class PageVO<T> {
    // 当前页数据列表
    private List<T> records;
    // 总条数
    private long total;
    // 每页条数
    private long size;
    // 当前页码
    private long current;
    // 总页数
    private long pages;

    // 构造方法，直接接收 MyBatis-Plus 的 Page 对象
    public PageVO(com.baomidou.mybatisplus.core.metadata.IPage<T> page) {
        this.records = page.getRecords();
        this.total = page.getTotal();
        this.size = page.getSize();
        this.current = page.getCurrent();
        this.pages = page.getPages();
    }
}