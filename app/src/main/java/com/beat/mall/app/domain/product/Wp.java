package com.beat.mall.app.domain.product;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class Wp {
    private Long lastId;
    private Integer page;
    private String keyword;
}
