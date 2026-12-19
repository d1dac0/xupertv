package com.lzy.okgo.callback;

import com.lzy.okgo.convert.FileConvert;
import java.io.File;
import okhttp3.Response;

public abstract class FileCallback extends AbsCallback<File> {
   private FileConvert convert;

   public FileCallback() {
      this(null);
   }

   public FileCallback(String var1) {
      this(null, var1);
   }

   public FileCallback(String var1, String var2) {
      FileConvert var3 = new FileConvert(var1, var2);
      this.convert = var3;
      var3.setCallback(this);
   }

   public File convertResponse(Response var1) {
      File var2 = this.convert.convertResponse(var1);
      var1.close();
      return var2;
   }
}
