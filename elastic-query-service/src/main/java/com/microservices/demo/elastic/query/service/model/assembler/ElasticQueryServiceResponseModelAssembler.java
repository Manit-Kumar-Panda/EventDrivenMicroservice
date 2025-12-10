package com.microservices.demo.elastic.query.service.model.assembler;

import com.microservices.demo.elastic.model.index.impl.TwitterIndexModel;
import com.microservices.demo.elastic.query.service.api.ElasticDocumentController;
import com.microservices.demo.elastic.query.service.model.ElasticQueryServiceResponseModel;
import com.microservices.demo.elastic.query.service.transformer.ElasticToResponseModelTransformer;
import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

/**
 * Created by ManitKumarPanda on 10/12/25.
 */

@Component
public class ElasticQueryServiceResponseModelAssembler extends
    RepresentationModelAssemblerSupport<TwitterIndexModel, ElasticQueryServiceResponseModel> {

  private final ElasticToResponseModelTransformer elasticToResponseModelTransformer;

  public ElasticQueryServiceResponseModelAssembler(
      ElasticToResponseModelTransformer elasticToResponseModelTransformer) {
    super(ElasticDocumentController.class, ElasticQueryServiceResponseModel.class);
    this.elasticToResponseModelTransformer = elasticToResponseModelTransformer;
  }

  @Override
  public ElasticQueryServiceResponseModel toModel(TwitterIndexModel entity) {
    ElasticQueryServiceResponseModel elasticQueryServiceResponseModel = elasticToResponseModelTransformer.getResponseModel(entity);
    elasticQueryServiceResponseModel.add(
        linkTo(methodOn(ElasticDocumentController.class).getDocumentById(entity.getId())) .withSelfRel());
    elasticQueryServiceResponseModel.add(
        linkTo(ElasticDocumentController.class)
            .withRel("documents"));
    return elasticQueryServiceResponseModel;
  }

  public List<ElasticQueryServiceResponseModel> toModels(List<TwitterIndexModel> twitterIndexModels){
    return twitterIndexModels.stream().map(this::toModel).toList();
  }

}
