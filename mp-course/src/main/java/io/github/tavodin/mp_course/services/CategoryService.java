package io.github.tavodin.mp_course.services;

import io.github.tavodin.mp_course.dto.CategoryDTO;
import io.github.tavodin.mp_course.dto.CategoryRequestDTO;
import io.github.tavodin.mp_course.entities.Category;
import io.github.tavodin.mp_course.exceptions.BusinessException;
import io.github.tavodin.mp_course.exceptions.DatabaseException;
import io.github.tavodin.mp_course.exceptions.ResourceNotFoundException;
import io.github.tavodin.mp_course.mappers.CategoryMapper;
import io.github.tavodin.mp_course.repositories.CategoryRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoryService {

    private CategoryRepository categoryRepository;
    private CategoryMapper categoryMapper;

    public CategoryService(CategoryRepository categoryRepository, CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    @Transactional(readOnly = true)
    public List<CategoryDTO> findAll() {
        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public CategoryDTO findById(Long id) {
        return categoryRepository.findById(id)
                .map(categoryMapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found!"));
    }

    @Transactional
    public CategoryDTO save(CategoryRequestDTO dto) {
        boolean existsName = categoryRepository.existsByNameIgnoreCase(dto.getName());

        if(existsName) {
            throw new BusinessException("Category name already exists: " + dto.getName());
        }

        Category entity = categoryMapper.toEntity(dto);
        entity = categoryRepository.save(entity);
        return categoryMapper.toDTO(entity);
    }

    @Transactional
    public CategoryDTO update(Long id, CategoryRequestDTO dto) {
        Category entity = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found!"));

        boolean existsName = categoryRepository.existsByNameIgnoreCase(dto.getName());

        if(existsName && !dto.getName().equals(entity.getName())) {
            throw new BusinessException("Category name already exists: " + dto.getName());
        }

        entity.setName(dto.getName());

        entity = categoryRepository.save(entity);

        return categoryMapper.toDTO(entity);
    }

    @Transactional
    public void delete(Long id) {
        try {
            Category entity = categoryRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found!"));

            categoryRepository.delete(entity);
        } catch (DataIntegrityViolationException e) {
            throw new DatabaseException("Category cannot be deleted. It has associated products!");
        }
    }
}
