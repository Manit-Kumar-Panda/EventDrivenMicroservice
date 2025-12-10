package com.microservices.demo.elastic.query.client.service.impl;

import com.microservices.demo.config.ElasticConfigData;
import com.microservices.demo.config.ElasticQueryConfigData;
import com.microservices.demo.elastic.model.index.impl.TwitterIndexModel;
import com.microservices.demo.elastic.query.client.exception.ElasticQueryClientException;
import com.microservices.demo.elastic.query.client.service.ElasticQueryClient;
import com.microservices.demo.elastic.query.client.util.ElasticQueryUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.mapping.IndexCoordinates;
import org.springframework.data.elasticsearch.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Created by ManitKumarPanda on 10/12/25.
 */

@Service
public class TwitterElasticQueryClient implements ElasticQueryClient<TwitterIndexModel> {

  private static final Logger LOG = LoggerFactory.getLogger(TwitterElasticQueryClient.class);

  @Autowired
  private ElasticConfigData elasticConfigData;

  @Autowired
  private ElasticQueryConfigData elasticQueryConfigData;

  @Autowired
  private ElasticsearchOperations elasticsearchOperations;

  @Autowired
  private ElasticQueryUtil<TwitterIndexModel> elasticQueryUtil;

  @Override
  public TwitterIndexModel getIndexModelById(String id) {
    Query query = elasticQueryUtil.getSearchQueryById(id);
    SearchHit<TwitterIndexModel> searchResult =
        elasticsearchOperations.searchOne(query, TwitterIndexModel.class, IndexCoordinates.of(elasticConfigData.getIndexName()));
    if (searchResult == null) {
      LOG.error("No document found at elasticsearch with id: {}", id);
      throw new ElasticQueryClientException("No document found at elasticsearch with id " + id);
    }
    LOG.info("Document with id:{} retrieved successfully", searchResult.getId());
    return searchResult.getContent();
  }

  @Override
  public List<TwitterIndexModel> getIndexModelByText(String text) {
    Query query =
        elasticQueryUtil.getSearchQueryByFieldText(elasticQueryConfigData.getTextField(), text);
    SearchHits<TwitterIndexModel> searchResults =
        elasticsearchOperations.search(query, TwitterIndexModel.class, IndexCoordinates.of(elasticConfigData.getIndexName()));
    LOG.info("{} of documents with text {} retrived successfully", searchResults.getTotalHits());
    return searchResults.get().map(SearchHit::getContent).collect(Collectors.toList());
  }

  @Override
  public List<TwitterIndexModel> getAllIndexModels() {
    Query query = elasticQueryUtil.getSearchQueryForAll();
    SearchHits<TwitterIndexModel> searchResults = elasticsearchOperations.search(query, TwitterIndexModel.class, IndexCoordinates.of(elasticConfigData.getIndexName()));
    LOG.info("{} of documents with text {} retrived successfully", searchResults.getTotalHits());
    return searchResults.get().map(SearchHit::getContent).collect(Collectors.toList());
  }
}
