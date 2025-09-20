package driver;

import mapper.TeacherMapper;
import model.Teacher;
import model.TeacherExample;
import org.apache.ibatis.session.SqlSession;
import util.SessionUtil;

public class SalaryUpdate {
    public static void main(String[] args) {
        try (SqlSession sqlSession = SessionUtil.getSession(true)) {
            TeacherMapper mapper = sqlSession.getMapper(TeacherMapper.class);
            Teacher teacher = new Teacher();
            teacher.setSal(1000);
            TeacherExample example = new TeacherExample();
            example.createCriteria().andAgeGreaterThan(27).andJobEqualTo("销售员");
            int rowsAffected = mapper.updateByExampleSelective(teacher, example);
            System.out.println("成功更新了 " + rowsAffected + " 条记录的工资。");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
