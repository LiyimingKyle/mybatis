import entity.Teacher;
import org.apache.ibatis.session.SqlSession;
import util.SessionUtil;

import java.util.List;

public class Test2 {
    public static void main(String[] args) {
        SqlSession sqlSession = SessionUtil.getSession(true);
        Double avgSal = sqlSession.selectOne("mapper.TeacherMapper.avgSalaryJilin");
        System.out.println(avgSal);
    }
}