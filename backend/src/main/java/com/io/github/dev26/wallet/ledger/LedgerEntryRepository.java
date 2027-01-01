package com.io.github.dev26.wallet.ledger;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LedgerEntryRepository extends JpaRepository<LedgerEntry, Long> {
    Optional<LedgerEntry> findByAccountIdAndRefTypeAndRefIdAndDirection(
            Long accountId, String refType, String refId, EntryDirection direction);

}
