package org.redis.wanfa.redisserver.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema
public class RenewScoreReqDto {

    @Schema(name = "用户id")
    @NotBlank(message = "用户id不能为空")
    private String userId;

    @Schema(name = "变化量")
    private Double delta = 0.0;

    @Schema(name = "变化模式", description = "0-清0；1-加/扣分")
    @NotNull(message = "修改模式不能为空")
    private Integer mode;
}
