package com.bigbee.bean.body;

public class KeyValueBean {
   private String name;
   private Object value;

   public KeyValueBean() {
   }

   public KeyValueBean(String var1, Object var2) {
      this.name = var1;
      this.value = var2;
   }

   public String getName() {
      return this.name;
   }

   public Object getValue() {
      return this.value;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void setValue(Object var1) {
      this.value = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("KeyValueBean{name='");
      var1.append(this.name);
      var1.append('\'');
      var1.append(", value='");
      var1.append(this.value);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }
}
