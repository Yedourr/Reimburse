package com.example.demo.vo;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ReimburseVO {
    // 1.报销单号
    private String reimburseId;
    // 2.单据状态
    private String status;
    // 3.报销人
    private String reimburserName;
    // 4.报销部门
    private String reimDepartmentName;
    // 5.费用归属公司
    private String reimCompanyName;
    // 6.业务类型
    private String businessTypeName;
    // 7.报销标题
    private String reimTitle;
    // 8.报销事由
    private String reimReason;
    // 9.补助金额
    private BigDecimal reimCount;
    // 10.创建时间
    private LocalDate createTime;
}