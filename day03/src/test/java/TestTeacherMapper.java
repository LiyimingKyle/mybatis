import entity.Teacher;
import mapper.TeacherMapper;
import org.apache.ibatis.session.SqlSession;
import util.SessionUtil;

public class TestTeacherMapper {
    public static void main(String[] args) {
        SqlSession sqlSession = SessionUtil.getSession(true);
        TeacherMapper teacherMapper = sqlSession.getMapper(TeacherMapper.class);
//        System.out.println(teacherMapper.selectAllTeachers());
        Teacher t = new Teacher();
        t.setId(null);
        t.setName("一二");
        t.setAddr("江苏省南京市");
        t.setAge(30);
        t.setJob("财务");
        t.setSal(100100);
        teacherMapper.insert(t);

    }
}
