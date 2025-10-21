package io.github.tavodin.mp_course.repositories;

import io.github.tavodin.mp_course.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
}
