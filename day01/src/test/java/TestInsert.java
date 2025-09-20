import com.mysql.cj.Session;
import entity.Teacher;
import org.apache.ibatis.session.SqlSession;
import util.SessionUtil;

import java.util.List;

public class TestInsert {
    public static void main(String[] args) {
        SqlSession sqlSession = SessionUtil.getSession(true);
        try {
            // 2. 插入数据
            Teacher t1 = new Teacher();
            t1.setId(1);
            t1.setName("张三");
            t1.setAddr("江苏省南京市");
            t1.setAge(35);
            t1.setJob("区域总监");
            t1.setSal(20000);
            sqlSession.insert("insert", t1);

            Teacher t2 = new Teacher();
            t2.setId(2);
            t2.setName("李四");
            t2.setAddr("江苏省苏州市");
            t2.setAge(32);
            t2.setJob("销售经理");
            t2.setSal(15000);
            sqlSession.insert("insert", t2);

            Teacher t3 = new Teacher();
            t3.setId(3);
            t3.setName("王五");
            t3.setAddr("四川省成都市");
            t3.setAge(26);
            t3.setJob("销售员");
            t3.setSal(8000);
            sqlSession.insert("insert", t3);

            Teacher t4 = new Teacher();
            t4.setId(4);
            t4.setName("赵六");
            t4.setAddr("吉林省长春市");
            t4.setAge(27);
            t4.setJob("财务");
            t4.setSal(10000);
            sqlSession.insert("insert", t4);

            Teacher t5 = new Teacher();
            t5.setId(5);
            t5.setName("刘七");
            t5.setAddr("吉林省吉林市");
            t5.setAge(24);
            t5.setJob("销售员");
            t5.setSal(6000);
            sqlSession.insert("insert", t5);

            Teacher t6 = new Teacher();
            t6.setId(6);
            t6.setName("吴八");
            t6.setAddr("陕西省西安市");
            t6.setAge(31);
            t6.setJob("销售员");
            t6.setSal(7000);
            sqlSession.insert("insert", t6);

        } finally {
            sqlSession.close();
        }

    }
}
