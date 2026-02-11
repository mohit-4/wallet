package com.example.wallet.service;

import com.example.wallet.dto.WalletRequest;
import com.example.wallet.dto.WalletResponse;
import com.example.wallet.entity.Wallet;
import com.example.wallet.exception.InsufficientFundsException;
import com.example.wallet.exception.WalletNotFoundException;
import com.example.wallet.repository.WalletRepository;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class WalletService {

    private final WalletRepository walletRepository;

    private static final int MAX_RETRIES = 5;

    public WalletService(WalletRepository walletRepository){
        this.walletRepository = walletRepository;

    }

    @Transactional
    public WalletResponse process(WalletRequest request) {

        int attempt = 0;

        while (attempt < MAX_RETRIES) {

            try {
                return execute(request);
            } catch (ObjectOptimisticLockingFailureException e) {
                attempt++;
                if (attempt >= MAX_RETRIES) throw e;
            }
        }

        throw new RuntimeException("Failed after retries");
    }

    public WalletResponse execute(WalletRequest request) {
        Wallet wallet = walletRepository.findById(request.getWalletId())
                .orElseThrow(() -> new WalletNotFoundException("Wallet Not Found"));

        switch (request.getOperationType()) {
            case DEPOSIT -> wallet.setBalance(wallet.getBalance().add(request.getAmount()));
            case WITHDRAW -> {
                if (wallet.getBalance().compareTo(request.getAmount()) < 0)
                    throw new InsufficientFundsException("Insufficient funds");
                wallet.setBalance(wallet.getBalance().subtract(request.getAmount()));
            }
        }
        walletRepository.save(wallet);

        return new WalletResponse(wallet.getId(), wallet.getBalance());
    }

    public WalletResponse getBalance(UUID id) {
        Wallet wallet = walletRepository.findById(id)
                .orElseThrow(() -> new WalletNotFoundException("Wallet not found"));
        return new WalletResponse(wallet.getId(), wallet.getBalance());
    }
}
