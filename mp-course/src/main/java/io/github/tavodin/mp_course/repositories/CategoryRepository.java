package io.github.tavodin.mp_course.repositories;

import io.github.tavodin.mp_course.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    boolean existsByNameIgnoreCase(String name);


}
