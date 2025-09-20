package mapper;

import entity.Teacher;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface TeacherMapper {
    @Select("select * from teacher")
    List<Teacher> selectAllTeachers();

    @Insert("insert into teacher values(#{id},#{name},#{addr},#{age},#{job},#{sal})")
    void insert(Teacher teacher);

    @Select("select * from teacher where addr like '江苏省%'")
    List<Teacher> selectByProvince();

    @Select("select avg(sal) from teacher where addr like '吉林省%'")
    double avgSalaryJilin();

    @Select("select count(*) from teacher where sal>5000")
    int countSalaryMoreThan5000();

    @Update(" update teacher\n" +
            "        set job = '销售经理'\n" +
            "        where age > 30 and job = '销售员'")
    int promoteSales();

    @Update("delete from teacher\n" +
            "        where age > 35")
    int deleteOlderEmployees();
}
