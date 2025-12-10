package com.microservices.demo.elastic.index.client.service;

import com.microservices.demo.elastic.model.index.IndexModel;

import java.util.List;

/**
 * Created by ManitKumarPanda on 06/11/25.
 */

public interface ElasticIndexClient<T extends IndexModel> {

  List<String> save(List<T> documents);

}
