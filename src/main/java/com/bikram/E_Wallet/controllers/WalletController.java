package com.bikram.E_Wallet.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
	
	@PutMapping
	public ResponseEntity<Wallet> updateWalletBalance(@RequestBody WalletDto walletDto){
		Wallet updatedWallet = walletService.updateWalletBalance(walletDto);
		return new ResponseEntity<Wallet>(updatedWallet, HttpStatus.OK);
	}
	
	@GetMapping
	public ResponseEntity<List<Wallet>> getAllWallets(){
		List<Wallet> walletList = walletService.getAllWallets();
		return new ResponseEntity<List<Wallet>>(walletList, HttpStatus.OK);
	}
	
	@GetMapping("/{walletId}")
	public ResponseEntity<Wallet> getWalletById(@PathVariable("walletId") Integer walletId){
		Wallet wallet = walletService.getWalletById(walletId);
		return new ResponseEntity<Wallet>(wallet, HttpStatus.OK);
	}
	
}
