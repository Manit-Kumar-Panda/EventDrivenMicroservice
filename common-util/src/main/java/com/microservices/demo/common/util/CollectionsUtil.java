package com.microservices.demo.common.util;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by ManitKumarPanda on 10/12/25.
 */

public class CollectionsUtil {

  private CollectionsUtil() {
  }

  private static class CollectionsUtilHolder {
    static final CollectionsUtil INSTANCE = new CollectionsUtil();
  }

  public static CollectionsUtil getInstance() {
    return CollectionsUtilHolder.INSTANCE;
  }

  public <T> List<T> getListFromIterable(Iterable<T> iterable){
    List<T> list = new ArrayList<>();
    for (T t : iterable) {
      list.add(t);
    }
    return list;
  }

}
