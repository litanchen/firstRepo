package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    // BaseMapper中有基本增删改查方法，基本操作无需写任何代码或mapper.xml
    // 若BaseMapper中的方法，不能满足要求可在此处写映射方法
}
