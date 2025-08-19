package com.lottery.lottery.controllers;

import com.lottery.lottery.entity.Q3NewLottery;
import com.lottery.lottery.repos.LotteryRepository;
import com.lottery.lottery.services.GovisethaService;
import com.lottery.lottery.services.JayodaService;
import com.lottery.lottery.services.LotteryService;
import com.lottery.lottery.services.Q3NewLotteryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lottery")
@CrossOrigin(
        origins = "*"
)
public class Controller {

    private final GovisethaService govisethaService;
    private final JayodaService jayodaService;
    private final LotteryService lotteryService;
    private final Q3NewLotteryService q3NewLotteryService;

    @Autowired
    public Controller(GovisethaService govisethaService, JayodaService jayodaService, LotteryService lotteryService, Q3NewLotteryService q3NewLotteryService) {
        this.govisethaService = govisethaService;
        this.jayodaService = jayodaService;
        this.lotteryService = lotteryService;
        this.q3NewLotteryService = q3NewLotteryService;
    }

    @GetMapping("/govisetha")
    public List<?> getAllgovisetha(){
        return govisethaService.getAllGovisethaResult();
    }

    @GetMapping("/jayoda")
    public List<?> getAlljayoda(){
        return jayodaService.getAllJayodaResult();
    }

    @GetMapping("/lotteries")
    public List<?> getAlllotteris(){
        return lotteryService.getAllLotteryResult();
    }

    @GetMapping("/q3Lottery")
    public List<?> getAllq3(){
        return q3NewLotteryService.getAllLotteryResults();
    }

    @PostMapping("/q3Lottery")
    public Q3NewLottery savelorri(
            @RequestParam String name,
            @RequestParam String drawDateStr,
            @RequestParam String numbers) {
        return q3NewLotteryService.saveLotteryResult(name, drawDateStr, numbers);
    }
}
