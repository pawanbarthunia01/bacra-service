package com.baccratable;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BaccratableGameServiceTests {
    private final BaccratableGameService service = new BaccratableGameService();

    @Test
    void testWinWhenSumLessThanFive() {
        assertEquals(BaccratableGameService.BetResult.WIN, service.evaluateUnderFiveBet(2, 2)); // sum = 4
        assertEquals(BaccratableGameService.BetResult.WIN, service.evaluateUnderFiveBet(1, 3)); // sum = 4
    }

    @Test
    void testLoseWhenSumGreaterThanFive() {
        assertEquals(BaccratableGameService.BetResult.LOSE, service.evaluateUnderFiveBet(3, 4)); // sum = 7
        assertEquals(BaccratableGameService.BetResult.LOSE, service.evaluateUnderFiveBet(5, 2)); // sum = 7
    }

    @Test
    void testTieWhenCardsAreSame() {
        assertEquals(BaccratableGameService.BetResult.TIE, service.evaluateUnderFiveBet(3, 3));
        assertEquals(BaccratableGameService.BetResult.TIE, service.evaluateUnderFiveBet(5, 5));
    }
}
