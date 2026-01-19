package com.bikram.E_Wallet.entities;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Wallet {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer walletId;
	private Float walletBalance;
	@CreationTimestamp
	private LocalDate walletCreatedDate;
	@UpdateTimestamp
	private LocalDate walletLastUpdatedDate;
	private Integer userId; // as user tale is present in a different micro-service, we can't use mapping here, instead we will check though a API call that the user with this user-id exists in the user table or not
	@Enumerated(EnumType.STRING)
	private WalletStatus walletStatus;
}
