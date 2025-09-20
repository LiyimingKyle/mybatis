import mapper.TeacherMapper;
import org.apache.ibatis.session.SqlSession;
import util.SessionUtil;

public class Test3 {
    public static void main(String[] args) {
        SqlSession sqlSession = SessionUtil.getSession(true);
        TeacherMapper mapper = sqlSession.getMapper(TeacherMapper.class);
        double avgSal = mapper.avgSalaryByProvince("江苏省");
        System.out.println(avgSal);
    }
}
