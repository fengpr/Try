package com.tjetc.service;

import com.tjetc.common.JsonResult;
import com.tjetc.emtity.Admin;
import com.tjetc.emtity.User;

public interface UserService {

    /**
     * 根据用户名和密码查询
     *
     * @param username
     * @param password
     * @return
     */
    JsonResult login(String username,String password);


}
