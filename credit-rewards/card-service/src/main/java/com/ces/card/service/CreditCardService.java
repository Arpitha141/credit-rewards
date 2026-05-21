package com.ces.card.service;

import java.util.List;

import com.ces.card.dto.AddCreditCardRequest;
import com.ces.card.entity.CreditCard;

public interface CreditCardService {
	
	public CreditCard addCreditCard(AddCreditCardRequest request);
	
	public List<CreditCard> getCustomerCreditCards(Long customerId);
	
	public void deleteCard(Long cardId);
	
	public void restoreCard(Long cardId);

}
