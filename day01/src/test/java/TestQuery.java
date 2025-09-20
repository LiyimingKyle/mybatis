import entity.Teacher;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import util.SessionUtil;

import java.io.InputStream;
import java.util.List;

public class TestQuery {
    public static void main(String[] args) {
        SqlSession sqlSession = SessionUtil.getSession(true);
        List<Teacher> selectAllTeachers = sqlSession.selectList("TeacherMapper.selectAllTeachers");
        for (Teacher teacher : selectAllTeachers) {
            System.out.println(teacher);
        }
        sqlSession.close();

    }
}
