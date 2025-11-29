package org.springjdbc;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springjdbc.config.StudentConfig;
import org.springjdbc.dao.StudentDao;
import org.springjdbc.dao.StudentDaoImpl;
import org.springjdbc.entities.Student;

import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

//        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
        ApplicationContext context = new AnnotationConfigApplicationContext(StudentConfig.class);
        StudentDao studentDao = context.getBean("studentDao", StudentDaoImpl.class);

        Student s1 = new Student(1, "Anshul", "Gurgaon");
        Student s2 = new Student(2, "Priya", "Indore");
        Student s3 = new Student(3, "Lavins", "San Diego");

        Integer result = studentDao.saveStudent(s1);
        System.out.println("Student saved to database. No of records created : "+result);
        result = studentDao.saveStudent(s2);
        System.out.println("Student saved to database. No of records created : "+result);
        result = studentDao.saveStudent(s3);
        System.out.println("Student saved to database. No of records created : "+result);

        s1.setName("Anshul Sharma");
        result = studentDao.updateStudent(s1);
        System.out.println("Student saved to database. No of records updated : "+result);

        System.out.println("Student fetched from db is " + studentDao.getStudent(s1.id()));

        System.out.println("All students stored in db are " + studentDao.getAllStudents());

        studentDao.deleteStudent(List.of(s1.id(), s2.id(), s3.id()));
        System.out.println("Student deleted from database. No of records deleted : "+result);

    }
}
