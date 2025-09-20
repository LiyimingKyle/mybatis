package mapper;

import entity.User;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

public interface UserMapper {
    List<User> selectUserWithRolesAndPermissions(@Param("uname") String uname, @Param("pwd") String pwd);

    void updateLastLoginTime(@Param("uid") Integer uid, @Param("lasttime") Date lasttime);
}
