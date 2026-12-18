package com.vinod.transferservice.repository;

import com.vinod.transferservice.entity.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface TransferRepository extends JpaRepository<Transfer, Long> {
    Optional<Transfer> findByFromAccountId(Long accountId);

    // join fetch avoids the N+1 problem: one query instead of 1 + N
    @Query("select t from Transfer t join fetch t.fromAccount join fetch t.toAccount")
    List<Transfer> findAllWithAccounts();
}

