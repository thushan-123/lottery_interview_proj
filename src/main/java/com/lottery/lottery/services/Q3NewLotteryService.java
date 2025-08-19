package com.lottery.lottery.services;

import com.lottery.lottery.entity.Q3NewLottery;
import com.lottery.lottery.repos.Q3NewLotteryRepository;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.List;

@Service
public class Q3NewLotteryService {

    private final Q3NewLotteryRepository q3NewLotteryRepository;

    public Q3NewLotteryService(Q3NewLotteryRepository q3NewLotteryRepository) {
        this.q3NewLotteryRepository = q3NewLotteryRepository;
    }


    public Q3NewLottery saveLotteryResult(String name, String drawDateStr, String numbers) {
        Q3NewLottery result = new Q3NewLottery();
        result.setLotteryName(name);

        LocalDate drawDate = LocalDate.parse(drawDateStr);
        result.setDrawDate(drawDate);

        result.setNumbers(numbers);
        result.setCreatedAt(new Timestamp(System.currentTimeMillis()));

        return q3NewLotteryRepository.save(result);
    }


    public List<Q3NewLottery> getAllLotteryResults() {
        return q3NewLotteryRepository.findAll();
    }

}

