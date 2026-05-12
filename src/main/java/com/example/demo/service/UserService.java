package com.example.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.entity.Student;
import com.example.demo.vo.ScoreVO;
import java.util.List;

public interface UserService {
    List<ScoreVO> getAllScores();
    List<ScoreVO> getScoreByName(String name);
    List<String> getMathOver120();
}
