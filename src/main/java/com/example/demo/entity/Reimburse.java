package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@TableName("reimburse")
public class Reimburse {
    // 主键,报销单ID
    @TableId(type = IdType.INPUT)
    private String ReimburseId;
    //单据状态
    private  String status;
    //报销人ID
    private String ReimburserId;
    //报销部门ID
    private  String ReimDepartmentId;
    //报销人公司ID
    private String ReimCompanyId;
    //业务类型ID
    private  String BusinessTypeId;
    //报销标题
    private String ReimTitle;
    //报销事由
    private  String ReimReason;
    //报销金额
    private BigDecimal ReimCount;
    //创建时间
    private LocalDate CreateTime;
    // 行程起止时间
    private  LocalDate TripStartTime;
    //行程终止时间
    private  LocalDate TripEndTime;


}
