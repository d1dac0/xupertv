package com.swlauthnew.module;

import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import kc.c;

public class AuthBean {
   private String TAG = "AuthBean";
   private String dateFormat1 = "yyyy-MM-dd HH:mm:ss";
   private String dateFormat2 = "yyyy-MM-dd";
   private String exchange_date;
   private String offservice_date;
   private List<AuthInfo> product;
   private int status;

   public String getExchange_date() {
      if (!TextUtils.isEmpty(this.exchange_date) && !c.e().equalsIgnoreCase("GMT+00:00") && !c.e().equalsIgnoreCase("UTC+00:00")) {
         Date var1 = c.b(this.exchange_date, this.dateFormat1);
         if (var1 != null) {
            this.exchange_date = new SimpleDateFormat(this.dateFormat1).format(var1);
         }
      }

      return this.exchange_date;
   }

   public String getOffservice_date() {
      if (!TextUtils.isEmpty(this.offservice_date) && !c.e().equalsIgnoreCase("GMT+00:00") && !c.e().equalsIgnoreCase("UTC+00:00")) {
         Date var1 = c.b(this.offservice_date, this.dateFormat2);
         if (var1 != null) {
            this.offservice_date = new SimpleDateFormat(this.dateFormat2).format(var1);
         }
      }

      return this.offservice_date;
   }

   public List<AuthInfo> getProduct() {
      return this.product;
   }

   public int getStatus() {
      return this.status;
   }

   public void setExchange_date(String var1) {
      this.exchange_date = var1;
   }

   public void setOffservice_date(String var1) {
      this.offservice_date = var1;
   }

   public void setProduct(List<AuthInfo> var1) {
      this.product = var1;
   }

   public void setStatus(int var1) {
      this.status = var1;
   }
}
