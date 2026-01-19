package com.bikram.E_Wallet.services;

import com.bikram.E_Wallet.dtos.WalletDto;
import com.bikram.E_Wallet.entities.Wallet;

public interface WalletService {

	Wallet addNewWallet(WalletDto walletDto);
	
}
