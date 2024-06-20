package com.sqm.entity.vo;

import cn.hutool.core.annotation.Alias;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 功能: 用户类输出类
 * 作者: 沙琪马
 * 日期: 2024/5/21 16:39
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserVO {
    @Alias("序号")
    private Integer id;
    @Alias("用户名")
    private String username;
    @Alias("昵称")
    private String name;
    @Alias("电话")
    private String phone;
    @Alias("邮箱")
    private String email;
    @Alias("地址")
    private String address;
    @Alias("头像")
    private String avatar;
    @Alias("角色")
    private String role;

    // 定义token
    private String token;
}
