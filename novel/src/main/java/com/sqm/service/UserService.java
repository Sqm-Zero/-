package com.sqm.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqm.entity.User;
import com.sqm.entity.dto.UserDTO;
import com.sqm.entity.vo.UserVO;


/**
 *  扩展自定义方法
 */
public interface UserService extends IService<User> {

    UserVO login(UserDTO userDTO);
}
