package com.cyyaw.ds;

import com.cyyaw.ds.dao.AuAdmin;
import com.cyyaw.ds.dao.AuAdminDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class IndexController {

    @Autowired
    private AuAdminDao adminDao;

    @Autowired
    JdbcTemplate jdbcTemplate;

    @RequestMapping("")
    public AuAdmin index(){
        AuAdmin root = adminDao.findAdminByAccountAndEnId("root", 1L);






        return root;
    }


}
