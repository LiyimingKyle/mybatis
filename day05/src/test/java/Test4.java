import mapper.TeacherMapper;
import org.apache.ibatis.session.SqlSession;
import util.SessionUtil;

public class Test4 {
    public static void main(String[] args) {
        SqlSession sqlSession = SessionUtil.getSession(true);
        TeacherMapper mapper = sqlSession.getMapper(TeacherMapper.class);
        mapper.updateByCity("江苏省南京市", "教师", 5000);
    }
}
