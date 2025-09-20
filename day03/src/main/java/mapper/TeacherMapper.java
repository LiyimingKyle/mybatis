package mapper;

import entity.Teacher;

import java.util.List;

public interface TeacherMapper {
    List<Teacher> selectAllTeachers();
    void insert(Teacher teacher);
    List<Teacher> selectByProvince();
    double avgSalaryJilin();
    int promoteSales();
    int deleteOlderEmployees();
}
