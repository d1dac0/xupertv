package com.lzy.okgo.db;

import java.util.ArrayList;
import java.util.List;

public class TableEntity {
   private List<ColumnEntity> list;
   public String tableName;

   public TableEntity(String var1) {
      this.tableName = var1;
      this.list = new ArrayList<>();
   }

   public TableEntity addColumn(ColumnEntity var1) {
      this.list.add(var1);
      return this;
   }

   public String buildTableString() {
      StringBuilder var3 = new StringBuilder("CREATE TABLE IF NOT EXISTS ");
      var3.append(this.tableName);
      var3.append('(');

      for (ColumnEntity var5 : this.list) {
         if (var5.compositePrimaryKey != null) {
            var3.append("PRIMARY KEY (");
            String[] var6 = var5.compositePrimaryKey;
            int var2 = var6.length;

            for (int var1 = 0; var1 < var2; var1++) {
               var3.append(var6[var1]);
               var3.append(",");
            }

            var3.deleteCharAt(var3.length() - 1);
            var3.append(")");
         } else {
            var3.append(var5.columnName);
            var3.append(" ");
            var3.append(var5.columnType);
            if (var5.isNotNull) {
               var3.append(" NOT NULL");
            }

            if (var5.isPrimary) {
               var3.append(" PRIMARY KEY");
            }

            if (var5.isAutoincrement) {
               var3.append(" AUTOINCREMENT");
            }

            var3.append(",");
         }
      }

      if (var3.toString().endsWith(",")) {
         var3.deleteCharAt(var3.length() - 1);
      }

      var3.append(')');
      return var3.toString();
   }

   public int getColumnCount() {
      return this.list.size();
   }

   public int getColumnIndex(String var1) {
      int var3 = this.getColumnCount();

      for (int var2 = 0; var2 < var3; var2++) {
         if (this.list.get(var2).columnName.equals(var1)) {
            return var2;
         }
      }

      return -1;
   }

   public String getColumnName(int var1) {
      return this.list.get(var1).columnName;
   }
}
