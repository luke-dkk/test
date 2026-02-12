package app;

import app.config.HibernateConfig;
import app.daos.CourseDAO;
import app.daos.StudentDAO;
import app.daos.TeacherDAO;
import app.entities.Course;
import app.entities.CourseName;
import app.entities.Student;
import app.entities.Teacher;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

public class App {

    private static EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();

    public static void initiate() {

        System.out.println("App initiated");
        StudentDAO studentDao = new StudentDAO(emf);
        CourseDAO courseDAO = new CourseDAO(emf);
        TeacherDAO teacherDAO = new TeacherDAO(emf);
//
//        Teacher teacher1 = Teacher.builder().email("ohanne@gmail.com").name("Johanne1").zoom("werty.dk").build();
//        System.out.println(teacherDAO.create(teacher1));
//
//        Course course = courseDAO.create(Course.builder().courseName(CourseName.SCIENCE).startDate(LocalDate.now()).endDate(LocalDate.now()).teacher(teacher1).build());
//
//        Student student = Student.builder().email("Niels@Gmail.com").createdAt(LocalDateTime.now()).name("Niels").course(course).updatedAt(LocalDateTime.now()).build();
//
//        courseDAO.create(course);
//
//        studentDao.create(student);


//        course.addStudent(student);


//        studentDao.create(student1);
//        studentDao.create(student2);
//        studentDao.create(student3);
//        studentDao.create(student4);



        for (int i = 1; i <= 3; i++) {
            Teacher teacher = new Teacher();
            teacher.setName("Teacher " + i);
            teacher.setEmail("teacher" + i + "@example.com");
            teacher.setZoom("zoom" + i + ".com");
            teacherDAO.create(teacher);

            for (int k = 1; k <= 3; k++) {
                Course department = new Course();
                department.setCourseName("Department " + k);
                department.setStartDate(LocalDate.now());
                department.setEndDate(LocalDate.now());
                department.setTeacher(teacher);
                courseDAO.create(department);

                for (int j = 1; j <= 1; j++) {
                    Student employee = new Student();
                    employee.setName("Employee " + j + " of Department " + k);
                    employee.setEmail("employee" + j + "@department" + k + ".com");
                    employee.setCreatedAt(LocalDateTime.now());
                    employee.setUpdatedAt(LocalDateTime.now());
                    employee.setCourse(department);
                    studentDao.create(employee);
                }
            }

        }

        Student student = new Student();
        student.setName("Niels");
        student.setEmail("rasmus");
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
//
        Teacher teacher1 = Teacher.builder().email("niels").name("Niels").zoom("niels.dk").build();
        teacherDAO.create(teacher1);
            Course course = Course.builder().courseName("Science").startDate(LocalDate.now()).endDate(LocalDate.now()).teacher(teacher1).build();

            courseDAO.create(course);

            course.addStudent(student);

            studentDao.create(student);

        course.printStudents();


        course.removeStudent(student);

            course.printStudents();

        System.err.println(student);
        System.out.println(course);
        System.err.println(teacher1);




        emf.close();
        System.out.println("App terminated");

        System.out.println("byebye");
        System.out.println("Hugs and kisses");
        System.out.println("Dont forget no oats next time!");
        System.out.println("Brutha");



    }
}
