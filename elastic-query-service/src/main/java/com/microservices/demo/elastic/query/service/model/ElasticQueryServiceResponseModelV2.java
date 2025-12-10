package com.microservices.demo.elastic.query.service.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDate;

/**
 * Created by ManitKumarPanda on 10/12/25.
 */


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class ElasticQueryServiceResponseModelV2 extends RepresentationModel<ElasticQueryServiceResponseModel> {
  private Long id;
  private Long userId;
  private String text;
  private LocalDate createdAt;
}
