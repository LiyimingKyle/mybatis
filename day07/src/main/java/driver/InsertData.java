package driver;

import mapper.TeacherMapper;
import model.Teacher;
import org.apache.ibatis.session.SqlSession;
import util.SessionUtil;

public class InsertData {
    public static void main(String[] args) {
        try (SqlSession sqlSession = SessionUtil.getSession(true)) {
            TeacherMapper mapper = sqlSession.getMapper(TeacherMapper.class);

            // 批量创建并插入数据
            Teacher t7 = new Teacher(7, "张丽", "江苏省南京市", 32, "销售员", 7000);
            mapper.insertSelective(t7);

            Teacher t8 = new Teacher(8, "张伟", "江苏省苏州市", 26, "职员", 5000);
            mapper.insertSelective(t8);

            Teacher t9 = new Teacher(9, "王晓", "上海市", 30, "区域总监", 20000);
            mapper.insertSelective(t9);

            Teacher t10 = new Teacher(10, "赵敏", "上海市", 25, "财务", 10000);
            mapper.insertSelective(t10);

            System.out.println("数据插入成功！");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
