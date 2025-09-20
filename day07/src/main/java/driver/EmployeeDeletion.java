package driver;

import mapper.TeacherMapper;
import model.TeacherExample;
import org.apache.ibatis.session.SqlSession;
import util.SessionUtil;

public class EmployeeDeletion {
    public static void main(String[] args) {
        try (SqlSession sqlSession = SessionUtil.getSession(true)) {
            TeacherMapper mapper = sqlSession.getMapper(TeacherMapper.class);
            TeacherExample example = new TeacherExample();
            example.createCriteria().andAddrLike("陕西%");

            int rowsAffected = mapper.deleteByExample(example);
            System.out.println("成功删除了 " + rowsAffected + " 条陕西省员工记录。");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
