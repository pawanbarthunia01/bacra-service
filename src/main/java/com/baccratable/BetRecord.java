package com.baccratable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class BetRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int card1;
    private int card2;
    private String result;

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public int getCard1() { return card1; }
    public void setCard1(int card1) { this.card1 = card1; }
    public int getCard2() { return card2; }
    public void setCard2(int card2) { this.card2 = card2; }
    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }
}

