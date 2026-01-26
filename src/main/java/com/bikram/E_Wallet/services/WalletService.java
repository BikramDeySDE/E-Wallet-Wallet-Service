package com.bikram.E_Wallet.services;

import java.util.List;

import com.bikram.E_Wallet.dtos.WalletDto;
import com.bikram.E_Wallet.entities.Wallet;

public interface WalletService {

	Wallet addNewWallet(WalletDto walletDto);
	
	Wallet updateWalletBalance(WalletDto walletDto);

	Wallet getWalletById(Integer walletId);

	List<Wallet> getAllWallets();
	
}
