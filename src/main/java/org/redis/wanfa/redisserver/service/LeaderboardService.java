package org.redis.wanfa.redisserver.service;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.redis.wanfa.redisserver.common.RestResponse;
import org.redis.wanfa.redisserver.dto.RenewScoreReqDto;
import org.redis.wanfa.redisserver.dto.UserRankDto;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class LeaderboardService {

    private static final String RANK_KEY = "leaderboard:score";

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    public void renewScore(RenewScoreReqDto reqDto) {

        String userId = reqDto.getUserId();
        double delta = reqDto.getDelta() == null ? 0.0 : reqDto.getDelta();
        Integer mode = reqDto.getMode();

        ZSetOperations<String,String> zsetOps = stringRedisTemplate.opsForZSet();
        if(mode == 0) {
            zsetOps.add(RANK_KEY,userId,0);
        }else if(mode == 1) {
            zsetOps.incrementScore(RANK_KEY,userId,delta);
        }

    }

//    public List<UserRankDto> getTopRank(int limit) {
//
//        if(limit <= 0 || limit > 100) {
//            log.info("查询Top N失败：limit超出1~100范围");
//            return ;
//        }
//
//
//    }
//
//    public void getUserRank(String userId) {
//
//    }
//
//    public void getAroundRank(String userId, int range) {
//
//    }
}
