package com.ces.card.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ces.card.client.CustomerClient;
import com.ces.card.dto.AddCreditCardRequest;
import com.ces.card.entity.CreditCard;
import com.ces.card.entity.repository.CreditCardRepository;

@Service
public class CreditCardServiceImpl implements CreditCardService{

	private final CreditCardRepository creditCardRepository;
	private final CustomerClient customerClient;
	
	public CreditCardServiceImpl(CreditCardRepository creditCardRepository , CustomerClient customerClient) {
		this.creditCardRepository = creditCardRepository;
		this.customerClient = customerClient;
	}
	
	@Override
	public CreditCard addCreditCard(AddCreditCardRequest request) {
		
		//validate Card Number format 
		if(!request.cardNumber().matches("\\d{16}")) {
			throw new RuntimeException("Invalid card number : must have 16 digits");
		}
		
		//Unique Card Number
		if(creditCardRepository.existsByCardNumberAndDeletedFalse(request.cardNumber())) {
			throw new RuntimeException("Card Number already exists");
		}
		
		//validate customer Id exists 
		
		try {
			customerClient.getCustomerById(request.customerId());
		}catch(Exception e) {
			throw new RuntimeException("Customer doen't exits by ID : " +request.customerId());
			
		}
		
		CreditCard cardRequest = new CreditCard(request.cardNumber(),request.cardHolderName(),request.expiryDate(),request.customerId());
		System.out.println(" Saving Credit Card ");
		
		CreditCard savedCard =  creditCardRepository.save(cardRequest);
		
		return savedCard;
	}

	@Override
	public List<CreditCard> getCustomerCreditCards(Long customerId) {
		return creditCardRepository.findByCustomerIdAndDeletedFalse(customerId);
	}

	@Override
	public void deleteCard(Long cardId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void restoreCard(Long cardId) {
		// TODO Auto-generated method stub
		
	}

}
