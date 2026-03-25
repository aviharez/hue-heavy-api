package com.project.hueheavy.repository;

import com.project.hueheavy.model.Formula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FormulaRepository extends JpaRepository<Formula, Long> {

    Optional<Formula> findByName(String name);

    boolean existsByName(String name);

    List<Formula> findByArtistIgnoreCase(String artist);

}
