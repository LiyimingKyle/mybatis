import org.apache.ibatis.session.SqlSession;
import util.SessionUtil;

public class Test4 {
    public static void main(String[] args) {
        SqlSession sqlSession = SessionUtil.getSession(true);
        sqlSession.delete("mapper.TeacherMapper.deleteOlderEmployees");
        System.out.println("删除成功");
    }
}
