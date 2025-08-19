package com.lottery.lottery.entity;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.time.LocalDate;

@Entity
@Table(
        name = "q3_new_lottery"
)
public class Q3NewLottery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(
            name = "lottery_name",
            nullable = false
    )
    private String lotteryName;

    @Column(
            name = "draw_date",
            nullable = false
    )
    private LocalDate drawDate;

    @Column(
            name = "numbers",
            nullable = false
    )
    private String numbers;

    @Column(
            name = "created_at",
            nullable = false,
            updatable = false
    )
    private java.sql.Timestamp createdAt;

    public Q3NewLottery() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLotteryName() {
        return lotteryName;
    }

    public void setLotteryName(String lotteryName) {
        this.lotteryName = lotteryName;
    }

    public String getNumbers() {
        return numbers;
    }

    public void setNumbers(String numbers) {
        this.numbers = numbers;
    }

    public LocalDate getDrawDate() {
        return drawDate;
    }

    public void setDrawDate(LocalDate drawDate) {
        this.drawDate = drawDate;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}
