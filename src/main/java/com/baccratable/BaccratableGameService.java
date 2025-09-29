package com.baccratable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BaccratableGameService {
    public enum BetResult {
        WIN, LOSE, TIE
    }

    @Autowired
    private BetRecordRepository betRecordRepository;

    /**
     * Evaluates the under_five bet based on two card values.
     *
     * @param card1 First card value
     * @param card2 Second card value
     * @return BetResult (WIN, LOSE, TIE)
     */
    public BetResult evaluateUnderFiveBet(int card1, int card2) {
        int sum = card1 + card2;
        if (card1 == card2 && sum >= 5) {
            return BetResult.TIE;
        }
        if (sum < 5) {
            return BetResult.WIN;
        } else {
            return BetResult.LOSE;
        }
    }

    public List<BetRecord> searchUnderFiveBets() {
        return betRecordRepository.findUnderFiveBets();
    }
}
