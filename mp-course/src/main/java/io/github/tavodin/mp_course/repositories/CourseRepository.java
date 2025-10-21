package io.github.tavodin.mp_course.repositories;

import io.github.tavodin.mp_course.entities.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
