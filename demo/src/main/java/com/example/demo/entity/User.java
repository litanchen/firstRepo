package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;


@Data //自动生成getter、setter、toString 等方法
@TableName("user")  // 数据库表名为类名首字母小写时，可以不用此注解
public class User {

    // 主键自增
    @TableId(type = IdType.AUTO)
    private Integer id;

    // 数据库字段是 user_name，实体类使用驼峰 userName
    private String userName;
    //属性名与数据库列名不一致时使用下方注解
    //@TableField("u_password")
    private String password;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
