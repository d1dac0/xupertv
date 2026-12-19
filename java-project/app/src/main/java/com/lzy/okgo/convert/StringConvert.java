package com.lzy.okgo.convert;

import okhttp3.Response;
import okhttp3.ResponseBody;

public class StringConvert implements Converter<String> {
   public String convertResponse(Response var1) {
      ResponseBody var2 = var1.body();
      return var2 == null ? null : var2.string();
   }
}
