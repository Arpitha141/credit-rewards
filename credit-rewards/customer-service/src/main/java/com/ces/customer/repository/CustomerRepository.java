package com.ces.customer.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ces.customer.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long>{
	
	//Page<Customer> findByIdAndDeletedFalse(Pageable pageable);
	
	Optional<Customer> findByIdAndDeletedFalse(Long id);
	
	
	@Query("SELECT c FROM Customer c WHERE c.deleted = false AND "
			+ "(LOWER(c.name) LIKE LOWER(CONCAT('%' , :searchTerm , '%')))")
	Page<Customer> searchByName(@Param("searchTerm") String searchTerm, Pageable pageable);
	 
	
	Page<Customer> findByDeletedFalse(Pageable pageable);
	
	boolean existsByEmailAndDeletedFalse(String email);
	
	//Find soft-deleted customer for restore
	Optional<Customer> findByEmailAndDeletedTrue(String email);

}
