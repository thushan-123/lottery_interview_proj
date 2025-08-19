package com.lottery.lottery.repos;

import com.lottery.lottery.entity.Q3NewLottery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Q3NewLotteryRepository extends JpaRepository<Q3NewLottery, Integer> {
}
