package com.baccratable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/bets")
public class BaccratableGameController {
    @Autowired
    private BetRecordRepository betRecordRepository;
    @Autowired
    private BaccratableGameService gameService;

    // Place a bet and save result
    @PostMapping
    public BetRecord placeBet(@RequestBody BetRecord bet) {
        BaccratableGameService.BetResult result = gameService.evaluateUnderFiveBet(bet.getCard1(), bet.getCard2());
        bet.setResult(result.name());
        return betRecordRepository.save(bet);
    }

    // Get all bets
    @GetMapping
    public List<BetRecord> getAllBets() {
        return betRecordRepository.findAll();
    }

    // Get bet by ID
    @GetMapping("/{id}")
    public BetRecord getBet(@PathVariable Long id) {
        return betRecordRepository.findById(id).orElse(null);
    }

    // Update bet
    @PutMapping("/{id}")
    public BetRecord updateBet(@PathVariable Long id, @RequestBody BetRecord bet) {
        Optional<BetRecord> existing = betRecordRepository.findById(id);
        if (existing.isPresent()) {
            BetRecord record = existing.get();
            record.setCard1(bet.getCard1());
            record.setCard2(bet.getCard2());
            BaccratableGameService.BetResult result = gameService.evaluateUnderFiveBet(bet.getCard1(), bet.getCard2());
            record.setResult(result.name());
            return betRecordRepository.save(record);
        }
        return null;
    }

    // Delete bet
    @DeleteMapping("/{id}")
    public void deleteBet(@PathVariable Long id) {
        betRecordRepository.deleteById(id);
    }
}

