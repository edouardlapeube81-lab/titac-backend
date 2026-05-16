package com.titac.repository;

import com.titac.model.Temoignage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TemoignageRepository extends JpaRepository<Temoignage, Long> {}
