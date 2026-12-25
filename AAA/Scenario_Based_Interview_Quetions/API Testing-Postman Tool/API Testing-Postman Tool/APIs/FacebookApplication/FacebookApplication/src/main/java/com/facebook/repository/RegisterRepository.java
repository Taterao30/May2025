package com.facebook.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.facebook.entity.Register;

@Repository
public interface RegisterRepository extends JpaRepository<Register, Long> {

	boolean existsByEmail(String email);
}
