package com.example.demo.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.mapper.ReimburseMapper;
import com.example.demo.vo.PageVO;
import com.example.demo.vo.ReimburseVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReimburseService {

    @Autowired
    private ReimburseMapper reimburseMapper;

    public PageVO<ReimburseVO> getReimbursePage(long current, long size) {
        // 直接创建VO分页对象
        Page<ReimburseVO> page = new Page<>(current, size);
        // 直接查询返回VO
        IPage<ReimburseVO> resultPage = reimburseMapper.selectReimbursePage(page);
        // 直接封装返回
        return new PageVO<>(resultPage);
    }
}