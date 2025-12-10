package com.microservices.demo.elastic.query.service.business.impl;

import com.microservices.demo.elastic.model.index.impl.TwitterIndexModel;
import com.microservices.demo.elastic.query.client.service.ElasticQueryClient;
import com.microservices.demo.elastic.query.service.api.ElasticDocumentController;
import com.microservices.demo.elastic.query.service.business.ElasticQueryService;
import com.microservices.demo.elastic.query.service.model.ElasticQueryServiceResponseModel;
import com.microservices.demo.elastic.query.service.model.assembler.ElasticQueryServiceResponseModelAssembler;
import com.microservices.demo.elastic.query.service.transformer.ElasticToResponseModelTransformer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by ManitKumarPanda on 10/12/25.
 */

@Service
public class TwitterElasticQueryService implements ElasticQueryService {

  private final static Logger LOG = LoggerFactory.getLogger(TwitterElasticQueryService.class);

  @Autowired
  private ElasticToResponseModelTransformer elasticToResponseModelTransformer;

  @Autowired
  private ElasticQueryClient<TwitterIndexModel> elasticQueryClient;

  @Autowired
  private ElasticQueryServiceResponseModelAssembler elasticQueryServiceResponseModelAssembler;

  @Override
  public ElasticQueryServiceResponseModel getDocumentById(String id) {
    LOG.info("Querying elasticsearch by id {}", id);
    return elasticQueryServiceResponseModelAssembler.toModel(elasticQueryClient.getIndexModelById(id));
  }

  @Override
  public List<ElasticQueryServiceResponseModel> getDocumentByText(String text) {
    LOG.info("Querying elasticsearch by text {}", text);
    return elasticQueryServiceResponseModelAssembler.toModels(elasticQueryClient.getIndexModelByText(text));
  }

  @Override
  public List<ElasticQueryServiceResponseModel> getAllDocuments() {
    LOG.info("Querying all documents in elasticsearch");
    return elasticQueryServiceResponseModelAssembler.toModels(elasticQueryClient.getAllIndexModels());
  }
}
