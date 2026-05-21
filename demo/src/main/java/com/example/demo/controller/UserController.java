package com.example.demo.controller;

import com.example.demo.common.enums.ResultCodeEnum;
import com.example.demo.common.exception.BusinessException;
import com.example.demo.common.result.Result;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")

public class UserController {
    @Autowired//或使用@Resource，注入UserServiceImpl对象bean
    private UserService userService;

//    //查询所有用户
//    @GetMapping("/list")
//    public List<User> getUserList() {
//        return userService.list();//会自动查询user表中的全部记录
//    }
//
//    @GetMapping("/get/{id}")
//    public User getUserById(@PathVariable int id) {
//        return userService.getById(id);//SELECT * FROM user WHERE id=?
//    }
//
//    @GetMapping("/listByIds")//查询多个id
//    public List<User> getUserByIds(@RequestParam("ids") List<Integer> ids) {
//        return userService.listByIds(ids);//SELECT * FROM user WHERE id IN ( ? , ? , ? )
//    }
//
//    @GetMapping("/listByMap")
//    public List<User> getUserByMap(@RequestParam Map<String, Object> map) {
//        System.out.println("listByMap");
//        System.out.println(map);
//        return userService.listByMap(map);
//    }
//
//    @PostMapping("/listByMap1")
//    public List<User> getUserByMap1(@RequestBody Map<String, Object> map) {
//        System.out.println("listByMap");
//        System.out.println(map);
//        return userService.listByMap(map);
//    }

    //查询所有用户
    @GetMapping("/list")
    public Result<List<User>> getUserList() {
        return Result.success(userService.list());//会自动查询user表中的全部记录
    }

    @GetMapping("/get/{id}")
    public Result<User> getUserById(@PathVariable int id) {
        return Result.success(userService.getById(id));//SELECT * FROM user WHERE id=?
    }

    @GetMapping("/listByIds")//查询多个id
    public Result<List<User>> getUserByIds(@RequestParam("ids") List<Integer> ids) {
        return Result.success(userService.listByIds(ids));//SELECT * FROM user WHERE id IN ( ? , ? , ? )
    }

    @GetMapping("/listByMap")
    public Result<List<User>> getUserByMap(@RequestParam Map<String, Object> map) {
        return Result.success(userService.listByMap(map));
    }

    @PostMapping("/listByMap1")
    public Result<List<User>> getUserByMap1(@RequestBody Map<String, Object> map) {
        return Result.success(userService.listByMap(map));
    }

    @PostMapping("/save")
    public Result<Integer> saveUser(@RequestBody User user) {
        boolean success = userService.save(user);
        if(!success) throw new BusinessException(ResultCodeEnum.BUSINESS_ERROR);
        return Result.success(user.getId());
    }
    @PutMapping("/update")
    public Result<Integer> putUser(@RequestBody User user) {
        boolean success = userService.updateById(user);
        if(!success) throw new BusinessException(ResultCodeEnum.BUSINESS_ERROR);
        return Result.success(user.getId());
    }
    @DeleteMapping("delete")
    public String deleteUser(@RequestBody User user) {
        userService.removeById(user.getId());
        return "success";
    }
}
