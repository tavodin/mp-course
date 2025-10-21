package io.github.tavodin.mp_course.mappers;

import io.github.tavodin.mp_course.dto.CourseDTO;
import io.github.tavodin.mp_course.entities.Course;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    CourseMapper INSTANCE = Mappers.getMapper(CourseMapper.class);

    CourseDTO toDto(Course entity);
}
