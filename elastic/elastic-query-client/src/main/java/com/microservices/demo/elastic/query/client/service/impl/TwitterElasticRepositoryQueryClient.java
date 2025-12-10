package com.microservices.demo.elastic.query.client.service.impl;

import com.microservices.demo.common.util.CollectionsUtil;
import com.microservices.demo.elastic.model.index.impl.TwitterIndexModel;
import com.microservices.demo.elastic.query.client.exception.ElasticQueryClientException;
import com.microservices.demo.elastic.query.client.repository.TwitterElasticsearchQueryRepository;
import com.microservices.demo.elastic.query.client.service.ElasticQueryClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Created by ManitKumarPanda on 10/12/25.
 */

@Primary
@Service
public class TwitterElasticRepositoryQueryClient implements ElasticQueryClient<TwitterIndexModel> {

  private static final Logger LOG = LoggerFactory.getLogger(TwitterElasticRepositoryQueryClient.class);

  @Autowired
  private TwitterElasticsearchQueryRepository twitterElasticsearchQueryRepository;

  @Override
  public TwitterIndexModel getIndexModelById(String id) {
    Optional<TwitterIndexModel> searchResult = twitterElasticsearchQueryRepository.findById(id);
    LOG.info("Document with id {} retrieved successfully",
        searchResult.orElseThrow(() ->
            new ElasticQueryClientException("No document found at elasticsearch with id " + id)).getId()
        );
    return searchResult.get();
  }

  @Override
  public List<TwitterIndexModel> getIndexModelByText(String text) {
    List<TwitterIndexModel> searchResult = twitterElasticsearchQueryRepository.findByText(text);
    LOG.info("{} of documents with text {} retrieved successfully", searchResult.size(), text);
    return searchResult;
  }

  @Override
  public List<TwitterIndexModel> getAllIndexModels() {
    List<TwitterIndexModel> all = CollectionsUtil.getInstance().getListFromIterable(twitterElasticsearchQueryRepository.findAll());
    return all;
  }
}
