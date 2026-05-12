package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("student")

public class Student {
    @TableId(type = IdType.AUTO)
    private int student_id;
    private String student_name;
    private String gender;
    private  int age;

}
