package com.cyyaw.ds.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

public interface AuAdminDao extends BaseMapper<AuAdmin> {

    @Select("select * from au_admin where account = #{account} and en_id = #{enId}")
    AuAdmin findAdminByAccountAndEnId(String account, Long enId);

}