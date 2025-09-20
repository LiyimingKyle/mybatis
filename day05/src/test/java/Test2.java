import entity.Teacher;
import mapper.TeacherMapper;
import org.apache.ibatis.session.SqlSession;
import util.SessionUtil;

import java.util.List;

public class Test2 {
    public static void main(String[] args) {
        SqlSession sqlSession = SessionUtil.getSession(true);
        TeacherMapper mapper = sqlSession.getMapper(TeacherMapper.class);
        List<Teacher> teachers = mapper.selectByCity("江苏省南京市");
        teachers.forEach(System.out::println);
    }
}
