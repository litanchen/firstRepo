package com.example.demo;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SpringBootTest
class DemoApplicationTests {
    @Resource
    private UserMapper userMapper;
    
    @Test
    void testSelectById(){
        //SELECT * FROM user WHERE id=?
        User user = userMapper.selectById(1);//通过ID查找
        System.out.println(user);
    }
    @Test
    void testSelectByIds(){
        ArrayList<Integer> ids = new ArrayList<>();
        ids.add(1);
        ids.add(2);
        //SELECT * FROM user WHERE id IN ( ? , ? )
        List<User> users = userMapper.selectByIds(ids);
        users.forEach(System.out::println);
    }
    @Test
    void testSelectByMap(){
        Map<String,Object> map = new HashMap<>();
        //map的key为数据库列名，map中的记录间为且的关系
        map.put("id",3);
        map.put("user_name","wangwu");
        //SELECT * FROM user WHERE (user_name = ? AND id = ?)
        userMapper.selectByMap(map);
    }
    @Test
    void testInsert(){
        User user = new User();
        user.setUserName("test");
        user.setPassword("123456");
        //INSERT INTO user ( user_name, password ) VALUES ( ?, ? )
        userMapper.insert(user);//插入
    }
    @Test
    void testUpdate(){
        User user = new User();
        user.setId(1);
        user.setPassword("23456");
        //UPDATE user SET password=? WHERE id=?
        userMapper.updateById(user);//更新
    }
    @Test
    void testDelete(){
        //DELETE FROM user WHERE id=?
        userMapper.deleteById(6);
    }
    @Test
    void testDeleteByIds(){
        ArrayList<Integer> ids = new ArrayList<>();
        ids.add(1);
        ids.add(2);
        //DELETE FROM user WHERE id IN ( ? , ? )
        userMapper.deleteByIds(ids);//删除多个
    }
    @Test
    void testDeleteByMap(){
        Map<String,Object> map = new HashMap<>();
        //map的key为数据库列名
        map.put("id",3);
        map.put("user_name","wangwu");
        //DELETE FROM user WHERE (user_name = ? AND id = ?)
        userMapper.deleteByMap(map);
    }

    @Test
    void testQueryWrapper(){
        //查询用户id大于1且小于5
//        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
//        queryWrapper.gt("id",1).lt("id",5);
        //SELECT * FROM user WHERE (id > ? AND id < ?)
//        List<User> users = userMapper.selectList(queryWrapper);
//        users.forEach(System.out::println);

        //使用LambdaQueryWrapper实现相同功能
        LambdaQueryWrapper<User>  queryWrapper = Wrappers.lambdaQuery();//new LambdaQueryWrapper<>()
        queryWrapper.gt(User::getId,1)
                    .lt(User::getId,5);
        List<User> users = userMapper.selectList(queryWrapper);
        users.forEach(System.out::println);
    }
    @Test
    void testQueryWrapper1(){
        //查询用户名中含有an的用户名和密码，并降序排列
        LambdaQueryWrapper<User>  queryWrapper = Wrappers.lambdaQuery();
        //SELECT user_name,password FROM user WHERE (user_name LIKE ?) ORDER BY id DESC
        queryWrapper.select(User::getUserName,User::getPassword)
                    .like(User::getUserName,"an")
                    .orderByDesc(User::getId);
        List<User> users = userMapper.selectList(queryWrapper);
        users.forEach(System.out::println);
    }

    @Test
    void testUpdateWrapper(){
        //将li姓用户密码改为23456
        //方法一使用UpdateWrapper
        // 1. 创建更新条件构造器
//        UpdateWrapper<User> updateWrapper = new UpdateWrapper<>();
        // 2. 设置 更新字段 + 新值 + 条件
//        updateWrapper.set("password", "23456")      // set password = '23456'
//                .likeRight("user_name", "li");       // where user_name LIKE 'li%'
        // 3. 执行更新
//        int rows = userMapper.update(null, updateWrapper);
//        System.out.println("更新行数：" + rows);

        //方法二 使用LambdaUpdateWrapper
//        LambdaUpdateWrapper<User> updateWrapper = Wrappers.lambdaUpdate();
//        updateWrapper.set(User::getPassword,"23456")
//                     .likeRight(User::getUserName,"li");
//        userMapper.update(updateWrapper);


        //方法三：实体对象 + 条件构造器
        // 封装要修改的字段
        User user = new User();
        user.setPassword("123456");

        LambdaQueryWrapper<User> cond = new LambdaQueryWrapper<>();
        cond.like(User::getUserName, "an");

        // 第一个参数：实体(要改的值)  第二个参数：where条件
        int rows = userMapper.update(user, cond);

    }

    @Test
    void testPage(){
        Page<User> page = new Page<>(1, 2);
        IPage<User> userPage = userMapper.selectPage(page, null);
        System.out.println(userPage);
    }
}
