import entity.Teacher;
import org.apache.ibatis.session.SqlSession;
import util.SessionUtil;

import java.util.List;

public class Test1 {
    public static void main(String[] args) {
        SqlSession sqlSession = SessionUtil.getSession(true);
        List<Teacher> jsTeachers = sqlSession.selectList("mapper.TeacherMapper.selectByProvince");
        for (Teacher jsTeacher : jsTeachers) {
            System.out.println(jsTeacher);
        }
    }
}

