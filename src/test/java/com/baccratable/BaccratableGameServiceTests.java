package com.baccratable;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class BaccratableGameServiceTests {
    private BetRecordRepository betRecordRepository;
    private BaccratableGameService service;

    @BeforeEach
    void setUp() {
        betRecordRepository = Mockito.mock(BetRecordRepository.class);
        service = new BaccratableGameService();
        // Use reflection to inject the mock repository
        try {
            var field = BaccratableGameService.class.getDeclaredField("betRecordRepository");
            field.setAccessible(true);
            field.set(service, betRecordRepository);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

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

    @Test
    void testSearchUnderFiveBets() {
        BetRecord bet1 = new BetRecord();
        bet1.setCard1(2);
        bet1.setCard2(2);
        bet1.setResult("WIN");
        BetRecord bet2 = new BetRecord();
        bet2.setCard1(1);
        bet2.setCard2(3);
        bet2.setResult("WIN");
        List<BetRecord> mockList = Arrays.asList(bet1, bet2);
        Mockito.when(betRecordRepository.findUnderFiveBets()).thenReturn(mockList);
        List<BetRecord> result = service.searchUnderFiveBets();
        assertEquals(2, result.size());
        assertEquals(2, result.get(0).getCard1());
        assertEquals(2, result.get(0).getCard2());
        assertEquals("WIN", result.get(0).getResult());
    }
}
