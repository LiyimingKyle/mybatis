import jdk.jshell.execution.Util;
import org.apache.ibatis.session.SqlSession;
import util.SessionUtil;

public class Test3 {
    public static void main(String[] args) {
        SqlSession sqlSession = SessionUtil.getSession(true);
        sqlSession.update("mapper.TeacherMapper.promoteSales");
        System.out.println("ok");
    }
}
