package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("Department")
public class Depart {
    //主键，自填，报销人部门ID
    @TableId(type = IdType.INPUT)
    private String ReimDepartmentId;
    //报销人部门序号
    private int ReimDepartmentNo;
    //报销人部门名称
    private String ReimDepartmentName;
}
