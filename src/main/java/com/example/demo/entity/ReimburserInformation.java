package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("reimburser_information")
public class ReimburserInformation {
    //主键，自填，报销人ID
    @TableId(type = IdType.INPUT)
    private String ReimburserId;
    //报销人姓名
    private String ReimburserName;
    //报销人序号
    private int ReimburserNo;
}
