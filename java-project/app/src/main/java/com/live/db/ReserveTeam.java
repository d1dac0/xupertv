package com.live.db;

import ne.k;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

@Table(name = "reserve_team")
public final class ReserveTeam {
   @Column(name = "t_alias")
   private String alias;
   @Column(name = "gid")
   private String gid = "";
   @Column(isId = true, name = "id")
   private long id;
   @Column(name = "t_logo")
   private String logo;
   @Column(name = "t_name")
   private String name;
   @Column(name = "t_id")
   private String teamId = "";

   public ReserveTeam() {
      this.name = "";
      this.alias = "";
      this.logo = "";
   }

   public final String getAlias() {
      return this.alias;
   }

   public final String getGid() {
      return this.gid;
   }

   public final long getId() {
      return this.id;
   }

   public final String getLogo() {
      return this.logo;
   }

   public final String getName() {
      return this.name;
   }

   public final String getTeamId() {
      return this.teamId;
   }

   public final void setAlias(String var1) {
      k.f(var1, "<set-?>");
      this.alias = var1;
   }

   public final void setGid(String var1) {
      k.f(var1, "<set-?>");
      this.gid = var1;
   }

   public final void setId(long var1) {
      this.id = var1;
   }

   public final void setLogo(String var1) {
      k.f(var1, "<set-?>");
      this.logo = var1;
   }

   public final void setName(String var1) {
      k.f(var1, "<set-?>");
      this.name = var1;
   }

   public final void setTeamId(String var1) {
      k.f(var1, "<set-?>");
      this.teamId = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ReserveTeam(id=");
      var1.append(this.id);
      var1.append(", gid='");
      var1.append(this.gid);
      var1.append("', teamId='");
      var1.append(this.teamId);
      var1.append("', name='");
      var1.append(this.name);
      var1.append("', alias='");
      var1.append(this.alias);
      var1.append("', logo='");
      var1.append(this.logo);
      var1.append("')");
      return var1.toString();
   }
}
