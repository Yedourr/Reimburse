package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("business_type")
public class BusinessType {
    //主键，自填，业务类型ID
    @TableId(type = IdType.INPUT)
    private String BusinessTypeId;
    //业务类型序号
    private String BusinessTypeNo;
    //业务类型名称
    private String BusinessTypeName;
    //上级业务类型ID，none表示最上级
    private String SuperiorId;
    //是否有下级节点：0=无，1=有
    private Integer thereSubordinateNode;



}
