package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.entity.Sc;
import com.example.demo.vo.ScoreVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface ScMapper extends BaseMapper<Sc> {

    // 1. 查询所有人的姓名，科目，成绩
    @Select("SELECT s.student_name AS studentName, " +
            "c.course_name AS courseName, " +
            "sc.score AS score " +
            "FROM sc " +
            "JOIN student s ON sc.student_id = s.student_id " +
            "JOIN course c ON sc.course_id = c.course_id")
    List<ScoreVO> getAllScores();

    // 2. 查询某个人的姓名，科目，分数
    @Select("SELECT s.student_name AS studentName, " +
            "c.course_name AS courseName, " +
            "sc.score AS score " +
            "FROM sc " +
            "JOIN student s ON sc.student_id = s.student_id " +
            "JOIN course c ON sc.course_id = c.course_id " +
            "WHERE s.student_name = #{name}")
    List<ScoreVO> getScoreByName(@Param("name") String name);

    // 3. 查询数学分数大于120的姓名
    @Select("SELECT DISTINCT s.student_name AS studentName " +
            "FROM sc " +
            "JOIN student s ON sc.student_id = s.student_id " +
            "JOIN course c ON sc.course_id = c.course_id " +
            "WHERE c.course_name = 'math' AND sc.score > 120")
    List<String> getMathOver120();
}