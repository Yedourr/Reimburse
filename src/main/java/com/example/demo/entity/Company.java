package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("company")
public class Company {
    //主键，自填，报销人公司ID
    @TableId(type = IdType.INPUT)
    private String ReimCompanyId;
    //报销人公司序号
    private int ReimCompanyNo;
    //报销人名字
    private String ReimCompanyName;
}
