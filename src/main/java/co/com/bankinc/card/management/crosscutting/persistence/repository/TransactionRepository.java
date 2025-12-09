package co.com.bankinc.card.management.crosscutting.persistence.repository;

import co.com.bankinc.card.management.crosscutting.persistence.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
