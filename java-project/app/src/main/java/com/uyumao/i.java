package com.uyumao;

public class i {
   public int a;
   public int b;
   public int c;
   public int d;
   public int e;
   public long f;

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("BatteryInfo{level=");
      var1.append(this.a);
      var1.append(", voltage=");
      var1.append(this.b);
      var1.append(", temperature=");
      var1.append(this.c);
      var1.append(", status=");
      var1.append(this.d);
      var1.append(", chargingType=");
      var1.append(this.e);
      var1.append(", ts=");
      var1.append(this.f);
      var1.append('}');
      return var1.toString();
   }
}
