package manl.learnweb.mapper;

import manl.learnweb.pojo.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper // 代表这是一个Mapper接口，运行时会自动生成实现类对象（代理对象），并交给ioc容器管理

public interface UserMapper {
    // 查询全部用户信息
    @Select("select * from tb_user")
    public List<User> list();

    // 根据ID删除数据，mybatis中#{}表示占位符，#{}中的内容会替换成参数值
    // 返回值是删除的行数
    @Select("delete from tb_user where id = #{id}")
    public Integer deleteById(Integer id);

    // 新增用户数据，values表示插入的值,多个参数可以直接对象封装
    // @options表示插入成功后，返回主键值给对象，这时getId生效
    @Options(useGeneratedKeys = true, keyColumn = "id")

    @Insert("insert into tb_user(username, name, age, gender, phone) " +
            "values(#{username}, #{name}, #{age}, #{gender}, #{phone})")
    public int insert(User user);

    // 更新员工数据
    @Update("update tb_user set username=#{username}, name=#{name}, age=#{age}, gender=#{gender}, phone=#{phone} where id=#{id}" )
    public int update(User user);

    // 根据ID查询用户，如果user类里的对象名不一样，则需要指定别名，或者用@Results注解
    // （推荐）或者开启驼峰命名自动映射开关，在application.properties中添加mybatis.configuration.map-underscore-to-camel-case=true
    @Select("select * from tb_user where id=#{id}")
    public User getById(Integer id);

    // 条件查询用户
    @Select("select * from tb_user where name like '%${name}%'")
    public List<User> listByName(String name);
    // 用concat字符串拼接函数
    @Select("select * from tb_user where name like concat('%',#{name},'%')")
    public List<User> listByName2(String name);


    // 除了@select注解，还可以使用xml文件进行关联，此时有三个条件
    // 1. xml文件必须放在src/main/resources/manl/learnweb/mappers目录下（同包同名）
    // 2. xml文件必须和Mapper接口方法名一致，返回类型一致
    // 3. xml文件的namespace属性必须和Mapper接口的全类名一致
    // 详情见xml文件，例子如下

    public List<User> listByName3(String name);


}
