package com.microservices.demo.elastic.index.client.service.impl;

import com.microservices.demo.elastic.index.client.repository.TwitterElasticsearchIndexRepository;
import com.microservices.demo.elastic.index.client.service.ElasticIndexClient;
import com.microservices.demo.elastic.model.index.impl.TwitterIndexModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by ManitKumarPanda on 09/11/25.
 */
//
//@Primary
//// Gives higher preference to this bean when multiple candidates are qualified to be autowired.\
@Service
@ConditionalOnProperty(name = "elastic-config.is-repository", havingValue = "true",
    matchIfMissing = true)
public class TwitterElasticRepositoryIndexClient implements ElasticIndexClient<TwitterIndexModel> {

  private final static Logger LOG =
      LoggerFactory.getLogger(TwitterElasticRepositoryIndexClient.class);

  @Autowired
  private TwitterElasticsearchIndexRepository twitterElasticsearchIndexRepository;

  @Override
  public List<String> save(List<TwitterIndexModel> documents) {
    List<TwitterIndexModel> repositoryResponse =
        (List<TwitterIndexModel>) twitterElasticsearchIndexRepository.saveAll(documents);
    List<String> ids = repositoryResponse.stream().map(TwitterIndexModel::getId).toList();
    LOG.info("Documents indexed successfully with type:{} and ids:{}",
        TwitterIndexModel.class.getName(), ids);
    return ids;
  }
}
