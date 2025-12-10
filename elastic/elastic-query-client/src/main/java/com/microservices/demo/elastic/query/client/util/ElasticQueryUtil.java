package com.microservices.demo.elastic.query.client.util;

import com.microservices.demo.elastic.model.index.IndexModel;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.query.Query;
import org.springframework.stereotype.Component;

/**
 * Created by ManitKumarPanda on 09/12/25.
 */

@Component
public class ElasticQueryUtil<T extends IndexModel> {

  public Query getSearchQueryById(String id) {
    return NativeQuery.builder()
        .withQuery(q -> q
            .ids(i -> i
                .values(id)
            )
        ).build();
  }

  public Query getSearchQueryByFieldText(String field, String text) {
    return NativeQuery.builder()
        .withQuery(q -> q
            .bool(b -> b
                .must(m -> m
                    .match(mt -> mt
                        .field(field)
                        .query(text)
                    )
                )
            )
        )
        .build();
  }

  public Query getSearchQueryForAll(){
    return NativeQuery.builder()
        .withQuery(q -> q
            .bool(b-> b
                .must(mt ->  mt.matchAll(
                    m -> m
                ))
            )).build();
  }

}
