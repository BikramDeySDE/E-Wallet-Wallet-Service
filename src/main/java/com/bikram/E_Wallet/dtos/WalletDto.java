package com.bikram.E_Wallet.dtos;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.bikram.E_Wallet.entities.WalletStatus;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WalletDto {
	
	private Integer walletId;
	private Float walletBalance;
	@CreationTimestamp
	private LocalDate walletCreatedDate;
	@UpdateTimestamp
	private LocalDate walletLastUpdatedDate;
	@NotNull(message = "userId must not be Blank !!")
	private Integer userId; // as user tale is present in a different micro-service, we can't use mapping here, instead we will check though a API call that the user with this user-id exists in the user table or not
	@Enumerated(EnumType.STRING)
	private WalletStatus walletStatus;

}
