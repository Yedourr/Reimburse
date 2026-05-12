package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("sc")

public class Sc {
    @TableId(type = IdType.AUTO)
    private int course_id;
    private int student_id;
    private int score;


}
