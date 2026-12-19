package com.request.converterFactory.bean;

import java.io.IOException;

public class ResultException extends IOException {
   private String errorMessage;
   private String returnCode;

   public ResultException(String var1, String var2) {
      this.returnCode = var1;
      this.errorMessage = var2;
   }

   public String getErrorMessage() {
      return this.errorMessage;
   }

   public String getReturnCode() {
      return this.returnCode;
   }

   public void setErrorMessage(String var1) {
      this.errorMessage = var1;
   }

   public void setReturnCode(String var1) {
      this.returnCode = var1;
   }
}
