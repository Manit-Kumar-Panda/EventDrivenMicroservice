package com.microservices.demo.kafka.to.elastic.service.transformer;

import com.microservices.demo.elastic.model.index.impl.TwitterIndexModel;
import com.microservices.demo.kafka.avro.model.TwitterAvroModel;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Created by ManitKumarPanda on 11/11/25.
 */

@Component
public class AvroToElasticModelTransformer {

  public List<TwitterIndexModel> getElasticModels(
      List<TwitterAvroModel> twitterAvroModels) {
    // Transformation logic from Avro model to Elastic model
    return twitterAvroModels.stream()
        .map(avroModel -> new TwitterIndexModel(
            String.valueOf(avroModel.getId()),
            avroModel.getUserId(), avroModel.getText().toString(),
            LocalDateTime.ofInstant(Instant.ofEpochMilli(avroModel.getCreatedAt()), ZoneId.systemDefault())
        ))
        .collect(Collectors.toList());
  }

}
