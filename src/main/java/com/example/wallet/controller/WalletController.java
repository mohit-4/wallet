package com.example.wallet.controller;

import com.example.wallet.dto.ApiResponse;
import com.example.wallet.dto.WalletRequest;
import com.example.wallet.dto.WalletResponse;
import com.example.wallet.service.WalletService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;

    @PostMapping("/wallet")
    public ApiResponse<WalletResponse> operate(@Valid @RequestBody
                                               WalletRequest request) {
        return ApiResponse.success(walletService.process(request));
    }

    @GetMapping("/wallets/{id}")
    public ApiResponse<WalletResponse> getBalance(@PathVariable
                                                  UUID id) {
        return ApiResponse.success(walletService.getBalance(id));
    }
}
