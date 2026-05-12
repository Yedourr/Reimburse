package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

@Data
@TableName("city")
public class City {
    //主键，自填，城市序号
    @TableId(type = IdType.INPUT)
    private int CityNo;
    //城市类型
    private int CityType;
    //城市名称
    private String CityName;
    //餐饮补贴
    private BigDecimal MealSubsidy;
    //交通补贴
    private BigDecimal TransportSubsidy;
    //通讯补贴
    private BigDecimal PhoneSubsidy;

}
