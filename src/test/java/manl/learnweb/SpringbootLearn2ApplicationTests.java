package manl.learnweb;

import manl.learnweb.pojo.User;
import manl.learnweb.mapper.UserMapper;
import org.apache.ibatis.mapping.Environment;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.List;

@SpringBootTest // springboot整合单元测试类注解
class SpringbootLearn2ApplicationTests {

    @Autowired // 自动注入
    private UserMapper userMapper;
    @Test
    public void testListUser() {
        List<User> list = userMapper.list();
        for (User user : list) {
            System.out.println(user);
        }
    }
    // 测试删除用户
    @Test
    void testDeleteUser() {
        int rows =userMapper.deleteById(1);
        System.out.println("影响行数：" + rows);
    }

    // 测试添加用户
    @Test
    void testAddUser() {
        User user = new User("zhangsan","张三",1, (short) 14, (short) 1, "12345678901" );
        int rows = userMapper.insert(user);
        System.out.println("影响行数：" + rows);
        System.out.println("添加成功，用户id：" + user.getId());
    }
    // 测试修改用户
    @Test
    void testUpdateUser() {
        User user = new User("lisi","李四",2, (short) 14, (short) 1, "12345678901" );
        int rows = userMapper.update(user);
        System.out.println("影响行数：" + rows);
    }
    // 测试查询用户
    @Test
    void testGetUserById() {
        User user = userMapper.getById(1);
        System.out.println(user);
    }

    // 测试条件查询用户
    @Test
    void testListByName3() {
        List<User> users = userMapper.listByName("大卫");
        System.out.println(users);
    }


}
