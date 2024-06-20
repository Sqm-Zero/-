package com.sqm.entity;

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
 * 功能:
 * 作者: 沙琪马
 * 日期: 2024/6/12 17:35
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@TableName("shujia")
public class Shujia {
    @TableId(type = IdType.AUTO)
    private Integer id;
    @Alias("用户名")
    @TableField("name")
    private String name;
    private String shuId;
    private String type;
    private Integer dianzhanshu;
}