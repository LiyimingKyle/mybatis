import entity.Permission;
import entity.Role;
import entity.User;
import mapper.UserMapper;
import org.apache.ibatis.session.SqlSession;
import util.SessionUtil;

import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入帐号：");
        String uname = scanner.nextLine();
        System.out.println("请输入密码：");
        String pwd = scanner.nextLine();

        try (SqlSession sqlSession = SessionUtil.getSession(true)) {
            UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
            List<User> users = userMapper.selectUserWithRolesAndPermissions(uname, pwd);
            users.forEach(System.out::println);
            if (users.isEmpty()) {
                System.out.println("帐号或密码错误！");
            } else {
                User user = users.get(0);
                System.out.println("欢迎您，" + user.getUname());

                // 更新最后登录时间
                userMapper.updateLastLoginTime(user.getUid(), new Date());
                System.out.println("最后访问时间已更新。");

                // 打印角色和权限
                System.out.println("您拥有以下角色：");
                for (Role role : user.getRoles()) {
                    System.out.println(" - " + role.getRname());
                    System.out.println("可操作菜单：");
                    for (Permission permission : role.getPermissions()) {
                        System.out.println("<a href='" + permission.getUrl() + "'>" + permission.getPname() + "</a>");
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
