package io.github.tavodin.mp_course.services;

import io.github.tavodin.mp_course.dto.CourseDTO;
import io.github.tavodin.mp_course.entities.Course;
import io.github.tavodin.mp_course.exceptions.ResourceNotFoundException;
import io.github.tavodin.mp_course.mappers.CourseMapper;
import io.github.tavodin.mp_course.repositories.CourseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CourseService {

    private CourseRepository courseRepository;
    private CourseMapper courseMapper;

    public CourseService(CourseRepository courseRepository, CourseMapper courseMapper) {
        this.courseRepository = courseRepository;
        this.courseMapper = courseMapper;
    }

    @Transactional(readOnly = true)
    public PagedModel<CourseDTO> findAllPaged(Pageable pageable) {
        Page<CourseDTO> page = courseRepository.findAll(pageable)
                .map(courseMapper::toDto);
        return new PagedModel<>(page);
    }

    @Transactional(readOnly = true)
    public CourseDTO findById(Long id) {
        Course entity = findCourseByIdOrElseThrownException(id);
        return courseMapper.toDto(entity);
    }

    @Transactional
    public void delete(Long id) {
        Course entity = findCourseByIdOrElseThrownException(id);
        courseRepository.delete(entity);
    }

    private Course findCourseByIdOrElseThrownException(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found!"));
    }
}
