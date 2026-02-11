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

public class App {

    private static EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();

    public static void initiate() {
        EntityManager em = emf.createEntityManager();

        System.out.println("App initiated");
        StudentDAO studentDao = new StudentDAO(emf);
        CourseDAO courseDAO = new CourseDAO(emf);
        TeacherDAO teacherDAO = new TeacherDAO(emf);

        Teacher teacher1 = Teacher.builder().email("ohanne@gmail.com").name("Johanne1").zoom("werty.dk").build();
        Teacher teacher2 = Teacher.builder().email("hanne@gmail.com").name("Johanne2").zoom("erty.dk").build();
        Teacher teacher3 = Teacher.builder().email("anne@gmail.com").name("Johanne3").zoom("qwerty.dk").build();
        Teacher teacher4 = Teacher.builder().email("ne@gmail.com").name("Johanne4").zoom("ty.dk").build();
        Teacher teacher5 = Teacher.builder().email("e@gmail.com").name("Johanne5").zoom("y.dk").build();


        System.out.println(teacherDAO.create(teacher1));
        teacherDAO.create(teacher2);
        teacherDAO.create(teacher3);
        teacherDAO.create(teacher4);
        teacherDAO.create(teacher5);

        Course course = Course.builder().courseName(CourseName.SCIENCE).startDate(LocalDate.now()).endDate(LocalDate.now()).teacher(teacher1).build();
        Course course1 = Course.builder().courseName(CourseName.MATH).startDate(LocalDate.now()).endDate(LocalDate.now()).teacher(teacher1).build();
        Course course2 = Course.builder().courseName(CourseName.ART).startDate(LocalDate.now()).endDate(LocalDate.now()).teacher(teacher1).build();
        Course course3 = Course.builder().courseName(CourseName.HISTORY).startDate(LocalDate.now()).endDate(LocalDate.now()).teacher(teacher1).build();
        Course course4 = Course.builder().courseName(CourseName.SPORTS).startDate(LocalDate.now()).endDate(LocalDate.now()).teacher(teacher1).build();

        courseDAO.create(course);
        courseDAO.create(course1);
        courseDAO.create(course2);
        courseDAO.create(course3);
        courseDAO.create(course4);

        Student student = Student.builder().email("Niels@Gmail.com").createdAt(LocalDateTime.now()).name("Niels").course(course).updatedAt(LocalDateTime.now()).build();
        Student student1 = Student.builder().email("Niels1@Gmail.com").createdAt(LocalDateTime.now()).name("Niels").course(course).updatedAt(LocalDateTime.now()).build();
        Student student2 = Student.builder().email("Niels2@Gmail.com").createdAt(LocalDateTime.now()).name("Niels").course(course).updatedAt(LocalDateTime.now()).build();
        Student student3 = Student.builder().email("Niels3@Gmail.com").createdAt(LocalDateTime.now()).name("Niels").course(course).updatedAt(LocalDateTime.now()).build();
        Student student4 = Student.builder().email("Niels@4Gmail.com").createdAt(LocalDateTime.now()).name("Niels").course(course).updatedAt(LocalDateTime.now()).build();

        studentDao.create(student);
        studentDao.create(student1);
        studentDao.create(student2);
        studentDao.create(student3);
        studentDao.create(student4);

        courseDAO.update(course);

        course.addStudent(student);
        course.addStudent(student1);
        course.addStudent(student2);
        course.addStudent(student3);
        course.addStudent(student4);

        course.removeStudent(student);
        System.out.println(courseDAO.update(course));
//        for (int i = 1; i <= 3; i++) {
//            Teacher teacher = new Teacher();
//            teacher.setName("Teacher " + i);
//            teacher.setEmail("teacher" + i + "@example.com");
//            teacher.setZoom("zoom" + i + ".com");
//            teacherDAO.create(teacher);
//
//            for (int k = 1; k <= 3; k++) {
//                Course department = new Course();
//                department.setCourseName("Department " + k);
//                department.setStartDate(LocalDate.now());
//                department.setEndDate(LocalDate.now());
//                department.setTeacher(teacher);
//                courseDAO.create(department);
//
//                for (int j = 1; j <= 1; j++) {
//                    Student employee = new Student();
//                    employee.setName("Employee " + j + " of Department " + k);
//                    employee.setEmail("employee" + j + "@department" + k + ".com");
//                    employee.setCreatedAt(LocalDateTime.now());
//                    employee.setUpdatedAt(LocalDateTime.now());
//                    employee.setCourse(department);
//                    studentDao.create(employee);
//                }
//            }
//        }



//        System.out.println(courseDAO.create(course));
//        System.out.println(courseDAO.create(course1));
//        System.out.println(courseDAO.create(course3));
//        System.out.println(courseDAO.create(course2));
//        System.out.println(courseDAO.create(course4));

//
////        Student student1 = Student.builder().email("Niels@Gmail.com").createdAt(LocalDateTime.now()).name("Niels").course(course).updatedAt(LocalDateTime.now()).build();
//        Student student2 = Student.builder().email("Niels@Gmail.com").createdAt(LocalDateTime.now()).name("Niels").updatedAt(LocalDateTime.now()).build();
////        Student student2 = Student.builder().email("Niels@Gmail.com").createdAt(LocalDateTime.now()).name("Niels").updatedAt(LocalDateTime.now()).course(course).build();
//        course.addStudent(student2);
//        studentDao.create(student2);


//        Student student = Student.builder().email("Niels@Gmail.com").createdAt(LocalDateTime.now()).name("Niels").course(course).updatedAt(LocalDateTime.now()).build();
//        Student student = Student.builder().email("Niels@Gmail.com").createdAt(LocalDateTime.now()).name("Niels").course(Course.builder().courseName(CourseName.ART)..build())updatedAt(LocalDateTime.now()).build();

//        System.out.println(studentDao.create(student2));
//
//        System.out.println(studentDao.getAll());
//
//        System.out.println(studentDao.getById(1));









        emf.close();
        System.out.println("App terminated");

        System.out.println("byebye");
        System.out.println("Hugs and kisses");
        System.out.println("Dont forget no oats next time!");
        System.out.println("Brutha");



    }
}
