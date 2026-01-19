package com.bikram.E_Wallet.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bikram.E_Wallet.dtos.WalletDto;
import com.bikram.E_Wallet.entities.Wallet;
import com.bikram.E_Wallet.services.WalletService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/wallet")
public class WalletController {

	@Autowired
	private WalletService walletService;
	
	@PostMapping
	public ResponseEntity<Wallet> addNewWallet(@RequestBody @Valid WalletDto walletDto){
		Wallet addedWallet = walletService.addNewWallet(walletDto);
		return new ResponseEntity<Wallet>(addedWallet, HttpStatus.CREATED);
	}
}
