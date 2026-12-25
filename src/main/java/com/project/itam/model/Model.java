package com.project.itam.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;

@Getter
@Setter
@NoArgsConstructor
public class Model {
    private Long modelId;
    private String modelNm;
    private Long categoryId;
    private String categoryNm;
    private Timestamp createDt;
    private Long createBy;
    private Timestamp updateDt;
    private Long updateBy;
}
