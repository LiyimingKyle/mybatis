package driver;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import mapper.TeacherMapper;
import model.Teacher;
import model.TeacherExample;
import org.apache.ibatis.session.SqlSession;
import util.SessionUtil;

import java.util.List;

public class PaginationQuery {
    public static void main(String[] args) {
        try(SqlSession sqlSession = SessionUtil.getSession(true)) {
            TeacherMapper mapper = sqlSession.getMapper(TeacherMapper.class);
            TeacherExample example = new TeacherExample();
            example.createCriteria().andAddrLike("江苏%");
            PageHelper.startPage(1,3);
            List<Teacher> teachersPage1 = mapper.selectByExample(example);
            PageInfo<Teacher> pageInfo = new PageInfo<>(teachersPage1);
            System.out.println("总记录数：" + pageInfo.getTotal());
            System.out.println("当前页码：" + pageInfo.getPageNum());
            System.out.println("每页显示条数：" + pageInfo.getPageSize());
            System.out.println("总页数：" + pageInfo.getPages());
            System.out.println("---第一页数据---");
            pageInfo.getList().forEach(System.out::println);

            PageHelper.startPage(2, 3);
            List<Teacher> teachersPage2 = mapper.selectByExample(example);
            System.out.println("总记录数：" + pageInfo.getTotal());
            System.out.println("当前页码：" + pageInfo.getPageNum());
            System.out.println("每页显示条数：" + pageInfo.getPageSize());
            System.out.println("总页数：" + pageInfo.getPages());
            System.out.println("---第二页数据---");
            teachersPage2.forEach(System.out::println);

        }
    }
}
