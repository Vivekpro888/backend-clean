package mmm.demo.service;

import mmm.demo.model.WalletTransaction;
import mmm.demo.repository.WalletTransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WalletTransactionServiceAdmin {

    @Autowired
    private WalletTransactionRepository transactionRepository;

    public List<WalletTransaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
}
