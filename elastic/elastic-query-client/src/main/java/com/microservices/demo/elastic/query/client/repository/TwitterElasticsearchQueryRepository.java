package com.microservices.demo.elastic.query.client.repository;

import com.microservices.demo.elastic.model.index.impl.TwitterIndexModel;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Created by ManitKumarPanda on 10/12/25.
 */

@Repository
public interface TwitterElasticsearchQueryRepository
    extends ElasticsearchRepository<TwitterIndexModel, String> {

  List<TwitterIndexModel> findByText(String text);

}
