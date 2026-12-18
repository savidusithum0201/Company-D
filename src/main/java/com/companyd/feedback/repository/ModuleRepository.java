package com.companyd.feedback.repository;

import com.companyd.feedback.model.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ModuleRepository
        extends JpaRepository<Module, Long> {

    Optional<Module> findByModuleCode(String moduleCode);

    boolean existsByModuleCode(String moduleCode);
}