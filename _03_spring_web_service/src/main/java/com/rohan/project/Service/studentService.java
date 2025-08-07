package com.rohan.project.Service;

import com.rohan.project.Dao.studentDao;
import com.rohan.project.Model.Student;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class studentService {

    studentDao studentDao;

    public Student getStudentById(int id) {
        return studentDao.findById(id).get();
    }

    public List<Student> getAllStudents() {
        return studentDao.findAll();
    }

    public void addStudent(Student student) {
        studentDao.save(student);
    }

    public void updateStudent(Student student) {
        Optional<Student> existing = studentDao.findById(student.getId());
        if (existing.isPresent()) {
            studentDao.save(student); // update
        } else {
            throw new RuntimeException("Student not found with ID: " + student.getId());
        }
    }

    public void deleteStudent(int id) {
        studentDao.deleteById(id);
    }
}
