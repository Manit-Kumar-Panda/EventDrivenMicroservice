package com.microservices.demo.elastic.query.client.service;

import com.microservices.demo.elastic.model.index.IndexModel;

import java.util.List;

/**
 * Created by ManitKumarPanda on 10/12/25.
 */

public interface ElasticQueryClient<T extends IndexModel> {

  T getIndexModelById(String id);

  List<T> getIndexModelByText(String text);

  List<T> getAllIndexModels();

}
