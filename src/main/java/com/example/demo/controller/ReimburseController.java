package com.example.demo.controller;

import com.example.demo.service.ReimburseService;
import com.example.demo.vo.PageVO;
import com.example.demo.vo.ReimburseVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reimburse")
public class ReimburseController {

    @Autowired
    private ReimburseService reimburseService;

    @GetMapping("/page")
    public PageVO<ReimburseVO> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size) {
        return reimburseService.getReimbursePage(current, size);
    }
}