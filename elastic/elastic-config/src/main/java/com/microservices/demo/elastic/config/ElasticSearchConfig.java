package com.microservices.demo.elastic.config;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.json.jackson.JacksonJsonpMapper;
import co.elastic.clients.transport.ElasticsearchTransport;
import co.elastic.clients.transport.rest_client.RestClientTransport;
import com.microservices.demo.config.ElasticConfigData;
import org.apache.http.HttpHost;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestClientBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.elasticsearch.client.ClientConfiguration;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchConfiguration;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.repository.config.EnableElasticsearchRepositories;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

/**
 * Created by ManitKumarPanda on 25/10/25.
 */

@Configuration
@EnableElasticsearchRepositories(basePackages = "com.microservices.demo.elastic") // required to scan and find elastic repositories
public class ElasticSearchConfig extends ElasticsearchConfiguration {

  @Autowired
  private ElasticConfigData elasticConfigData;

  @Override
  public ClientConfiguration clientConfiguration() {
    return ClientConfiguration.builder()
        .connectedTo("localhost:9200")
        .build();
  }

  @Bean
  public ElasticsearchClient elasticsearchClient() {
    UriComponents serverUri =
        UriComponentsBuilder.fromHttpUrl(elasticConfigData.getConnectionUrl()).build();

    RestClientBuilder builder = RestClient.builder(
            new HttpHost(serverUri.getHost(), serverUri.getPort(), serverUri.getScheme())
        )
        .setRequestConfigCallback(requestConfigBuilder ->
            requestConfigBuilder
                .setConnectionRequestTimeout(elasticConfigData.getConnectionTimeoutMs())
                .setSocketTimeout(elasticConfigData.getSocketTimeoutMs())
        );

    // Create the low-level client
    RestClient restClient = builder.build();

    // Bridge RestClient → Java API client
    ElasticsearchTransport transport =
        new RestClientTransport(restClient, new JacksonJsonpMapper());

    // Return the high-level Elasticsearch client
    return new ElasticsearchClient(transport);
  }

  @Bean(name = "customElasticsearchTemplate")
  public ElasticsearchOperations elasticsearchTemplate() {
    ElasticsearchTransport transport =
        ((RestClientTransport)((ElasticsearchClient) elasticsearchClient())._transport());

    return new org.springframework.data.elasticsearch.client.elc.ElasticsearchTemplate(
        new ElasticsearchClient(transport)
    );
  }

}
