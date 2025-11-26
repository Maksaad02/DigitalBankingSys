package org.maksaad.transactionservice.feign;

import org.maksaad.transactionservice.dto.AccountDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "ACCOUNT-SERVICE")
public interface AccountServiceClient {

    @GetMapping("/accounts/{id}")
    AccountDTO getAccountById(@PathVariable Long id);

    @PutMapping("/accounts/{id}")
    AccountDTO updateAccount(@PathVariable Long id, @RequestBody AccountDTO accountDTO);
}

