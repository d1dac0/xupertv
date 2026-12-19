package com.live.db;

import ne.k;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

@Table(name = "reserve_channel")
public final class ReserveChannel {
   @Column(name = "c_code")
   private String code;
   @Column(name = "gid")
   private String gid = "";
   @Column(isId = true, name = "id")
   private long id;
   @Column(name = "c_name")
   private String name;

   public ReserveChannel() {
      this.code = "";
      this.name = "";
   }

   public final String getCode() {
      return this.code;
   }

   public final String getGid() {
      return this.gid;
   }

   public final long getId() {
      return this.id;
   }

   public final String getName() {
      return this.name;
   }

   public final void setCode(String var1) {
      k.f(var1, "<set-?>");
      this.code = var1;
   }

   public final void setGid(String var1) {
      k.f(var1, "<set-?>");
      this.gid = var1;
   }

   public final void setId(long var1) {
      this.id = var1;
   }

   public final void setName(String var1) {
      k.f(var1, "<set-?>");
      this.name = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ReserveChannel(id='");
      var1.append(this.id);
      var1.append("', gid='");
      var1.append(this.gid);
      var1.append("', code='");
      var1.append(this.code);
      var1.append("', name='");
      var1.append(this.name);
      var1.append("')");
      return var1.toString();
   }
}
