package org.redis.wanfa.redisserver.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.redis.wanfa.redisserver.common.RestResponse;
import org.redis.wanfa.redisserver.dto.RenewScoreReqDto;
import org.redis.wanfa.redisserver.dto.UserRankDto;
import org.redis.wanfa.redisserver.service.LeaderboardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "积分排行榜", description = "排行榜相关接口")
@RestController
@RequestMapping(path = "/api/leaderboard/")
public class LeaderboardController {

    @Resource
    private LeaderboardService leaderboardService;

    @PostMapping("renewScore")
    @Operation(summary = "更新分数", description = "重置/增减分数")
    public RestResponse<Void> renewScore(@Valid @RequestBody RenewScoreReqDto reqDto) {
        leaderboardService.renewScore(reqDto);
        return new RestResponse<>((Object) null);
    }

//    @GetMapping("top/{limit}")
//    @Operation(summary = "获取Top N", description = "查询排名前N位的用户名、排名")
//    public RestResponse<List<UserRankDto>> getTopRank(@PathVariable(value = "limit") int limit) {
//        return new RestResponse<>(leaderboardService.getTopRank(limit));
//    }
//
//    @GetMapping("rank/{userId}")
//    @Operation(summary = "用户排名", description = "查询用户排名")
//    public RestResponse<Integer> getUserRank(@PathVariable("userId") String userId) {
//        return leaderboardService.getUserRank(userId);
//    }
//
//    @PostMapping("around/{userId}")
//    @Operation(summary = "用户附近的排名", description = "获取用户附近的排名")
//    public RestResponse<List<UserRankDto>> getAroundRank(@PathVariable("userId") String userId,
//                                                         @RequestParam(name = "range", defaultValue = "5") int range) {
//        return leaderboardService.getAroundRank(userId,range);
//    }

}
