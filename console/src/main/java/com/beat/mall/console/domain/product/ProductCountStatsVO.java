package com.beat.mall.console.domain.product;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class ProductCountStatsVO {
    private String year;
    private String month;
    private String day;
    private Integer totalCount;
}
