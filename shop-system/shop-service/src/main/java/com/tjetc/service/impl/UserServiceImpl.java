package com.tjetc.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.tjetc.common.JsonResult;
import com.tjetc.common.JwtTokenUtil;
import com.tjetc.dao.AdminMapper;
import com.tjetc.dao.UserMapper;
import com.tjetc.emtity.Admin;
import com.tjetc.emtity.User;
import com.tjetc.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class UserServiceImpl implements UserService {
    //token过期时间，单位毫秒
    @Value("${jwt.token.expired}")
    private Integer tokenExpired;
    @Autowired
    private UserMapper userMapper;




    @Override
    public JsonResult login(String username, String password) {

        JsonResult jsonResult=checkUsernameAndPassword(username,password);
        if(jsonResult.getState()!=0){
            return jsonResult;
        }
        //根据用户名和密码查询用户，如果查询结果为null，说明用户名或者密码不正确，否则登录成功
        User user=userMapper.selectByUsernameAndPassword(username,password);
        if(user==null){
            return JsonResult.fail("用户名或者密码不正确");
        }else{
            //登录成功，生成token  并把token返回给前端
            Map<String,Object> claims =new HashMap<>();
            claims.put("id",user.getId());
            claims.put("username",user.getUsername());
            String token = JwtTokenUtil.generateToken(claims,"admin",tokenExpired);
            //密码设置为null，不能给前端，属于敏感信息
            user.setPassword(null);
            //返回前端的message是token  同时还有admin对象信息 （不包括密码）
            return JsonResult.success(token,user);
        }
    }








    /**
     * 校验用户名和密码
     *
     * @param username
     * @param password
     * @return
     */
    private JsonResult checkUsernameAndPassword(String username,String password){
        if(StringUtils.isAnyBlank(username,password)){
            return JsonResult.fail("用户名或者密码不能为空");
        }
        //校验长度
        if(StringUtils.length(username)<3 && StringUtils.length(username)>10){
            return JsonResult.fail("用户名的长度是3-10字符");
        }
        if(StringUtils.length(password)<3 && StringUtils.length(password)>20){
            return JsonResult.fail("密码的长度是3-20字符");
        }
        return JsonResult.success("");
    }


}
