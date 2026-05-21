package com.ces.card.entity.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ces.card.entity.CreditCard;

@Repository
public interface CreditCardRepository extends JpaRepository<CreditCard, Long>{
	
	boolean existsByCardNumberAndDeletedFalse(String cardNumber);
	
	List<CreditCard> findByCustomerIdAndDeletedFalse(Long customerId);
	
	Optional<CreditCard> findByIdAndDeletedFalse(Long id);

}
