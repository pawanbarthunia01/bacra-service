package com.baccratable;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface BetRecordRepository extends JpaRepository<BetRecord, Long> {
    @Query("SELECT b FROM BetRecord b WHERE b.card1 + b.card2 < 5")
    List<BetRecord> findUnderFiveBets();
}
