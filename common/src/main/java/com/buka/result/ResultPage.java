package com.buka.result;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResultPage {
    private int pageNum;
    private int pageSize;
    private long total;
    private Object list;
}
