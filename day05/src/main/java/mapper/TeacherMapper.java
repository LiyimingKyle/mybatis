package mapper;

import entity.Teacher;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface TeacherMapper {
    void batchInsert(List<Teacher> teachers);
    List<Teacher> selectByCity(String city);
    double avgSalaryByProvince(String province);
    int updateByCity(@Param("city") String city, @Param("newJob") String newJob, @Param("newSal") Integer newSal);
    int deleteByIds(List<Integer> ids);
}
