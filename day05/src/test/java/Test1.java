import entity.Teacher;
import mapper.TeacherMapper;
import org.apache.ibatis.session.SqlSession;
import util.SessionUtil;

import java.util.Arrays;
import java.util.List;

public class Test1 {
    public static void main(String[] args) {
        SqlSession sqlSession = SessionUtil.getSession(true);
        TeacherMapper mapper = sqlSession.getMapper(TeacherMapper.class);
        List<Teacher> teachers = Arrays.asList(
                new Teacher(1, "张三", "江苏省南京市", 35, "区域总监", 20000),
                new Teacher(2, "李四", "江苏省苏州市", 32, "销售经理", 15000),
                new Teacher(3, "王五", "四川省成都市", 26, "销售员", 8000),
                new Teacher(4, "赵六", "吉林省长春市", 27, "财务", 10000),
                new Teacher(5, "刘七", "吉林省吉林市", 24, "销售员", 6000),
                new Teacher(6, "吴八", "陕西省西安市", 31, "销售员", 7000)
        );
        mapper.batchInsert(teachers);
    }
}
