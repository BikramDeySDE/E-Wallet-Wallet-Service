package com.bikram.E_Wallet.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bikram.E_Wallet.entities.Wallet;

public interface WalletRepository extends JpaRepository<Wallet, Integer> {

}
