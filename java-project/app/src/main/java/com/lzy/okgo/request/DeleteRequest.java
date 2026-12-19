package com.lzy.okgo.request;

import com.lzy.okgo.model.HttpMethod;
import com.lzy.okgo.request.base.BodyRequest;
import okhttp3.Request;
import okhttp3.RequestBody;

public class DeleteRequest<T> extends BodyRequest<T, DeleteRequest<T>> {
   public DeleteRequest(String var1) {
      super(var1);
   }

   @Override
   public Request generateRequest(RequestBody var1) {
      return this.generateRequestBuilder(var1).delete(var1).url(super.url).tag(super.tag).build();
   }

   @Override
   public HttpMethod getMethod() {
      return HttpMethod.DELETE;
   }
}
