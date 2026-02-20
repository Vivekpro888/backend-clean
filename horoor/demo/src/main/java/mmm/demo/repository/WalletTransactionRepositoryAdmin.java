package mmm.demo.repository;

import mmm.demo.model.WalletTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WalletTransactionRepositoryAdmin extends JpaRepository<WalletTransaction, Long> {
}