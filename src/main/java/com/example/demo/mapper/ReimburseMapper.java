package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.vo.ReimburseVO;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ReimburseMapper {

    @Select("SELECT " +
            "r.reimburse_id, " +
            "r.status, " +
            "ri.reimburser_name AS reimburserName, " +
            "d.reimdepartment_name AS reimDepartmentName, " +
            "c.reimcompany_name AS reimCompanyName, " +
            "bt.businesstype_name AS businessTypeName, " +
            "r.reim_title AS reimTitle, " +
            "r.reim_reason AS reimReason, " +
            "r.reim_count AS reimCount, " +
            "r.create_time AS createTime " +
            "FROM reimburse r " +
            "LEFT JOIN reimburser_information ri ON r.reimburser_id = ri.reimburser_id " +
            "LEFT JOIN department d ON r.reimdepartment_id = d.reimdepartment_id " +
            "LEFT JOIN company c ON r.reimcompany_id = c.reimcompany_id " +
            "LEFT JOIN business_type bt ON r.businesstype_id = bt.businesstype_id")
    IPage<ReimburseVO> selectReimbursePage(Page<ReimburseVO> page);
}