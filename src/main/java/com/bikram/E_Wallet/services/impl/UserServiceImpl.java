package com.bikram.E_Wallet.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.bikram.E_Wallet.services.UserService;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private RestTemplate template;

	@Override
	public boolean isPresent(Integer userId) {
		String url = "http://e-wallet-user-service/users/verify/" + userId;
		boolean isPresent = template.getForObject(url, Boolean.class);
		return isPresent;
	}

}
