package com.microservices.demo.elastic.query.service.business;

import com.microservices.demo.elastic.query.service.model.ElasticQueryServiceResponseModel;

import java.util.List;

/**
 * Created by ManitKumarPanda on 10/12/25.
 */

public interface ElasticQueryService {

  ElasticQueryServiceResponseModel getDocumentById(String id);

  List<ElasticQueryServiceResponseModel> getDocumentByText(String text);

  List<ElasticQueryServiceResponseModel> getAllDocuments();

}
