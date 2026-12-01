package com.factoryrewards.repo;import com.factoryrewards.model.RewardCode;import org.springframework.data.jpa.repository.JpaRepository;import java.util.Optional;
public interface RewardCodeRepository extends JpaRepository<RewardCode,Long>{Optional<RewardCode> findByCode(String code);long countByRedeemedTrue();long countByRedeemedFalse();}
