package com.factoryrewards.repo;import com.factoryrewards.model.RewardTransaction;import org.springframework.data.jpa.repository.JpaRepository;import java.util.List;
public interface RewardTransactionRepository extends JpaRepository<RewardTransaction,Long>{List<RewardTransaction> findTop100ByOrderByCreatedAtDesc();List<RewardTransaction> findByMobileOrderByCreatedAtDesc(String mobile);}
