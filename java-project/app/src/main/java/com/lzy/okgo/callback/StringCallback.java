package com.lzy.okgo.callback;

import com.lzy.okgo.convert.StringConvert;
import okhttp3.Response;

public abstract class StringCallback extends AbsCallback<String> {
   private StringConvert convert = new StringConvert();

   public String convertResponse(Response var1) {
      String var2 = this.convert.convertResponse(var1);
      var1.close();
      return var2;
   }
}
