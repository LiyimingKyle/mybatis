import mapper.TeacherMapper;
import org.apache.ibatis.session.SqlSession;
import util.SessionUtil;

import java.util.List;

public class Test5 {
    public static void main(String[] args) {
        SqlSession sqlSession = SessionUtil.getSession(true);
        sqlSession.getMapper(TeacherMapper.class).deleteByIds(List.of(1,2,3,4));
    }
}
