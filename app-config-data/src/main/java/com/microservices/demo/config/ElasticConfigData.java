package com.microservices.demo.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Created by ManitKumarPanda on 20/10/25.
 */

@Data
@Configuration
@ConfigurationProperties(prefix = "elastic-config")
public class ElasticConfigData {
  private String indexName;
  private String connectionUrl;
  private Integer connectionTimeoutMs;
  private Integer socketTimeoutMs;
}
