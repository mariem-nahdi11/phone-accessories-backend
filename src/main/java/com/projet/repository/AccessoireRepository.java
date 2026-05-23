package com.projet.repository;

import com.projet.model.Accessoire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccessoireRepository extends JpaRepository<Accessoire, Long> {}