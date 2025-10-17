package io.github.tavodin.mp_course.mappers;

import io.github.tavodin.mp_course.dto.CategoryRequestDTO;
import io.github.tavodin.mp_course.dto.CategoryDTO;
import io.github.tavodin.mp_course.entities.Category;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryMapper INSTANCE = Mappers.getMapper(CategoryMapper.class);

    CategoryDTO toDTO(Category category);
    Category toEntity(CategoryRequestDTO categoryDTO);
}
