package com.klef.fsad.exam.course;

public class Main {

    public static void main(String[] args) {

        CourseDAO dao = new CourseDAO();

        try {
            // 🔹 INSERT
            Course course = new Course(
                    "Java Programming",
                    "Core Java Course",
                    "Active",
                    "John",
                    4
            );

            int id = dao.insertCourse(course);
            System.out.println("Inserted Course ID: " + id);

            // 🔹 READ (Fetch by ID)
            Course fetchedCourse = dao.viewCourseById(id);

            if (fetchedCourse != null) {
                System.out.println("Fetched Course:");
                System.out.println(fetchedCourse);
            } else {
                System.out.println("Course not found");
            }

        } finally {
            HibernateUtil.shutdown();
        }
    }
}