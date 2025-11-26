package org.maksaad.transactionservice.service;

import org.maksaad.transactionservice.dto.AccountDTO;
import org.maksaad.transactionservice.dto.TransferRequest;
import org.maksaad.transactionservice.entity.Transaction;
import org.maksaad.transactionservice.feign.AccountServiceClient;
import org.maksaad.transactionservice.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountServiceClient accountServiceClient;

    @Transactional
    public Transaction transferFunds(TransferRequest request) {
        // Validate request
        if (request.getSourceAccountId().equals(request.getDestinationAccountId())) {
            throw new IllegalArgumentException("Source and destination accounts cannot be the same");
        }

        if (request.getAmount() <= 0) {
            throw new IllegalArgumentException("Transfer amount must be greater than zero");
        }

        // Fetch source account
        AccountDTO sourceAccount = accountServiceClient.getAccountById(request.getSourceAccountId());
        if (sourceAccount == null) {
            throw new IllegalArgumentException("Source account not found: " + request.getSourceAccountId());
        }

        // Fetch destination account
        AccountDTO destinationAccount = accountServiceClient.getAccountById(request.getDestinationAccountId());
        if (destinationAccount == null) {
            throw new IllegalArgumentException("Destination account not found: " + request.getDestinationAccountId());
        }

        // Check sufficient balance
        if (sourceAccount.getBalance() < request.getAmount()) {
            throw new IllegalStateException("Insufficient balance in source account. Available: " + sourceAccount.getBalance());
        }

        // Check currency match
        if (!sourceAccount.getCurrency().equals(destinationAccount.getCurrency())) {
            throw new IllegalArgumentException("Currency mismatch: Source account uses " + sourceAccount.getCurrency() + 
                    " but destination account uses " + destinationAccount.getCurrency());
        }

        // Debit source account
        sourceAccount.setBalance(sourceAccount.getBalance() - request.getAmount());
        accountServiceClient.updateAccount(request.getSourceAccountId(), sourceAccount);

        // Credit destination account
        destinationAccount.setBalance(destinationAccount.getBalance() + request.getAmount());
        accountServiceClient.updateAccount(request.getDestinationAccountId(), destinationAccount);

        // Save transaction record
        Transaction transaction = new Transaction();
        transaction.setSourceAccountId(request.getSourceAccountId());
        transaction.setDestinationAccountId(request.getDestinationAccountId());
        transaction.setAmount(request.getAmount());
        transaction.setTimestamp(java.time.LocalDateTime.now());

        return transactionRepository.save(transaction);
    }
}

