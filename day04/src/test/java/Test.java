import entity.Teacher;
import org.apache.ibatis.session.SqlSession;
import util.SessionUtil;

import java.util.List;

public class Test {
    public static void main(String[] args) {
        SqlSession sqlSession = SessionUtil.getSession(true);
       int countSalaryMoreThan5000 = sqlSession.selectOne("countSalaryMoreThan5000");
        System.out.println(countSalaryMoreThan5000);
    }
}
