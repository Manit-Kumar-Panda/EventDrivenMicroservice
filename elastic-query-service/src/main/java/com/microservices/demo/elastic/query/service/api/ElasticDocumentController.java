package com.microservices.demo.elastic.query.service.api;

import com.microservices.demo.elastic.query.service.business.ElasticQueryService;
import com.microservices.demo.elastic.query.service.model.ElasticQueryServiceRequestModel;
import com.microservices.demo.elastic.query.service.model.ElasticQueryServiceResponseModel;
import com.microservices.demo.elastic.query.service.model.ElasticQueryServiceResponseModelV2;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Created by ManitKumarPanda on 10/12/25.
 */

@RestController
@RequestMapping(value = "/documents")
public class ElasticDocumentController {

  private final static Logger LOG = LoggerFactory.getLogger(ElasticDocumentController.class);

  @Autowired
  private ElasticQueryService elasticQueryService;

  @GetMapping("/v1")
  public @ResponseBody ResponseEntity<List<ElasticQueryServiceResponseModel>> getAllDocuments() {
    List<ElasticQueryServiceResponseModel> response = elasticQueryService.getAllDocuments();
    LOG.info("Elasticsearch returned {} of documents", response.size());
    return ResponseEntity.ok(response);
  }


  @GetMapping("/v1/{id}")
  public @ResponseBody ResponseEntity<ElasticQueryServiceResponseModel> getDocumentById(
      @PathVariable("id") @NotEmpty String id) {
    ElasticQueryServiceResponseModel elasticQueryServiceResponseModel =
        elasticQueryService.getDocumentById(id);
    LOG.info("Elasticsearch returned document with id {}", id);
    return ResponseEntity.ok(elasticQueryServiceResponseModel);
  }

  @GetMapping("/v2/{id}")
  public @ResponseBody ResponseEntity<ElasticQueryServiceResponseModelV2> getDocumentByIdV2(
      @PathVariable("id") @NotEmpty String id) {
    ElasticQueryServiceResponseModelV2 elasticQueryServiceResponseModel =
        getV2Model(elasticQueryService.getDocumentById(id));
    LOG.info("Elasticsearch returned document with id {}", id);
    return ResponseEntity.ok(elasticQueryServiceResponseModel);
  }

  @PostMapping("/v1/get-document-by-text")
  public @ResponseBody ResponseEntity<List<ElasticQueryServiceResponseModel>> getDocumentByText(
      @RequestBody @Valid ElasticQueryServiceRequestModel elasticQueryServiceRequestModel) {
    List<ElasticQueryServiceResponseModel> response =
        elasticQueryService.getDocumentByText(elasticQueryServiceRequestModel.getText());
    return ResponseEntity.ok(response);
  }

  //  Util method to convert v1 to v2 method
  private ElasticQueryServiceResponseModelV2 getV2Model(
      ElasticQueryServiceResponseModel elasticQueryServiceResponseModel) {
    ElasticQueryServiceResponseModelV2 elasticQueryServiceResponseModelV2 =
        ElasticQueryServiceResponseModelV2.builder()
            .id(Long.parseLong(elasticQueryServiceResponseModel.getId()))
            .text(elasticQueryServiceResponseModel.getText())
            .userId(elasticQueryServiceResponseModel.getUserId())
            .createdAt(elasticQueryServiceResponseModel.getCreatedAt()).build();
    elasticQueryServiceResponseModelV2.add(elasticQueryServiceResponseModel.getLinks());
    return elasticQueryServiceResponseModelV2;
  }

}
