package com.lzy.okgo.db;

public class ColumnEntity {
   public String columnName;
   public String columnType;
   public String[] compositePrimaryKey;
   public boolean isAutoincrement;
   public boolean isNotNull;
   public boolean isPrimary;

   public ColumnEntity(String var1, String var2) {
      this(var1, var2, false, false, false);
   }

   public ColumnEntity(String var1, String var2, boolean var3, boolean var4) {
      this(var1, var2, var3, var4, false);
   }

   public ColumnEntity(String var1, String var2, boolean var3, boolean var4, boolean var5) {
      this.columnName = var1;
      this.columnType = var2;
      this.isPrimary = var3;
      this.isNotNull = var4;
      this.isAutoincrement = var5;
   }

   public ColumnEntity(String... var1) {
      this.compositePrimaryKey = var1;
   }
}
