package com.microservices.demo.elastic.index.client.service.impl;

import com.microservices.demo.config.ElasticConfigData;
import com.microservices.demo.elastic.index.client.service.ElasticIndexClient;
import com.microservices.demo.elastic.index.client.util.ElasticIndexUtil;
import com.microservices.demo.elastic.model.index.impl.TwitterIndexModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.IndexedObjectInformation;
import org.springframework.data.elasticsearch.core.mapping.IndexCoordinates;
import org.springframework.data.elasticsearch.core.query.IndexQuery;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by ManitKumarPanda on 06/11/25.
 */

@Service
@ConditionalOnProperty(name = "elastic-config.is-repository", havingValue = "false")
public class TwitterElasticIndexClient implements ElasticIndexClient<TwitterIndexModel> {

  private static final Logger LOG = LoggerFactory.getLogger(TwitterElasticIndexClient.class);

  @Autowired
  private ElasticConfigData elasticConfigData;

  @Autowired
  private ElasticsearchOperations elasticsearchOperations;
      // helps to index and query against elasticSearch

  @Autowired
  private ElasticIndexUtil<TwitterIndexModel> elasticIndexUtil;

  @Override
  public List<String> save(List<TwitterIndexModel> documents) {

    List<IndexQuery> indexQueries = elasticIndexUtil.getIndexQueries(documents);
    List<IndexedObjectInformation> documentObjects = elasticsearchOperations.bulkIndex(indexQueries,
        IndexCoordinates.of(elasticConfigData.getIndexName()));
    List<String> documentIds = documentObjects.stream().map(IndexedObjectInformation::id).toList();
    LOG.info("Documents indexed successfully with type:{} and ids:{}",
        TwitterIndexModel.class.getName(), documentIds);
    return documentIds;
  }
}
