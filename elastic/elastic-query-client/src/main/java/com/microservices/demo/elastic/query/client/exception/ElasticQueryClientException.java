package com.microservices.demo.elastic.query.client.exception;

/**
 * Created by ManitKumarPanda on 10/12/25.
 */

public class ElasticQueryClientException extends RuntimeException {

  public ElasticQueryClientException() {
  }

  public ElasticQueryClientException(String message) {
    super(message);
  }

  public ElasticQueryClientException(String message, Throwable cause) {
    super(message, cause);
  }
}
