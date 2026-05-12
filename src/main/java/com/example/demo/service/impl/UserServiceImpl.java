package com.example.demo.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.entity.Student;
import com.example.demo.mapper.ScMapper;
import com.example.demo.mapper.UserMapper;
import com.example.demo.service.UserService;
import com.example.demo.vo.ScoreVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private ScMapper scMapper;

    @Override
    public List<ScoreVO> getAllScores(){
        return scMapper.getAllScores();
    }
    @Override
    public  List<ScoreVO> getScoreByName(String name){
        return  scMapper.getScoreByName(name);
    }
    @Override
    public List<String> getMathOver120(){
        return scMapper.getMathOver120();
    }

}
