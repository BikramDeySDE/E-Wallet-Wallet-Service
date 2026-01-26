package com.bikram.E_Wallet.services.impl;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.bikram.E_Wallet.dtos.WalletDto;
import com.bikram.E_Wallet.entities.Wallet;
import com.bikram.E_Wallet.exceptions.ApplicationException;
import com.bikram.E_Wallet.repositories.WalletRepository;
import com.bikram.E_Wallet.services.UserService;
import com.bikram.E_Wallet.services.WalletService;

@Service
public class WalletServiceImpl implements WalletService {
	
	@Autowired
	private WalletRepository walletRepository;
	
	@Autowired	
	private UserService userService;
	
	@Value("${welcomeOffer}")
	private float welcomeOffer;

	@Override
	public Wallet addNewWallet(WalletDto walletDto) {
		// if user exists with this user-id, then wallet will be created, otherwise exception will be thrown
		if (userService.isPresent(walletDto.getUserId())) {
			Wallet wallet = new Wallet();
			BeanUtils.copyProperties(walletDto, wallet);
			wallet.setWalletBalance(welcomeOffer);
			Wallet addedWallet =  walletRepository.save(wallet);
			return addedWallet;
		}
		throw new ApplicationException("User doesn't exist with user-id : " + walletDto.getUserId());
	}

	@Override
	public Wallet updateWalletBalance(WalletDto walletDto) {
		Wallet wallet = walletRepository.findById(walletDto.getWalletId()).orElseThrow(()->new ApplicationException("Wallet doesn't exist with wallet-id : " + walletDto.getWalletId()));
		wallet.setWalletBalance(walletDto.getWalletBalance());
		Wallet updatedWallet = walletRepository.save(wallet);
		return updatedWallet;
	}

	@Override
	public Wallet getWalletById(Integer walletId) {
		Wallet wallet = walletRepository.findById(walletId).orElseThrow(()->new ApplicationException("Wallet doesn't exist with wallet-id : " + walletId));
		return wallet;
	}

	@Override
	public List<Wallet> getAllWallets() {
		List<Wallet> walletList = walletRepository.findAll();
		return walletList;
	}

}
