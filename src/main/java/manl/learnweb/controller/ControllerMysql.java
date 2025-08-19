package manl.learnweb.controller;

import lombok.RequiredArgsConstructor;
import manl.learnweb.mapper.UserMapper;
import manl.learnweb.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
// 此处使用@RequiredArgsConstructor注解，会自动生成构造函数，并传入UserMapper对象
public class ControllerMysql {
    private final UserMapper userMapper;
    @RequestMapping("/ListUser")
    public List<User> ListUser() {
        List<User> list = userMapper.list();
        for (User user : list) {
            System.out.println(user);

        }
        return list;
    }
    @RequestMapping("/DeleteUser")
    // 这里只有一个参数，需要用required=false
    public String DeleteUser(@RequestParam(required = false) Integer id) {
        if (id == null) {
            return "ID参数不能为空";
        }

        Integer result = userMapper.deleteById(id);

        System.out.println("影响行数：" + result);
        return "删除成功，影响行数：" + result;

    }
    @RequestMapping("/AddUser")
    public String AddUser(User user) {
        int rows = userMapper.insert(user);
        System.out.println("影响行数：" + rows);
        System.out.println("添加成功，用户id：" + user.getId());
        return "添加成功，用户id：" + user.getId();
    }
    @RequestMapping("/UpdateUser")
    public String UpdateUser(User user) {
        int rows = userMapper.update(user);
        System.out.println("影响行数：" + rows);
        return "更新成功，影响行数：" + rows;
    }


}
