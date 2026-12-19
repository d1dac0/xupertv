package com.live.db;

import java.util.ArrayList;
import ne.k;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

@Table(name = "reserve_match")
public final class ReserveMatch {
   private ArrayList<ReserveChannel> channels;
   @Column(autoGen = false, isId = true, name = "gid")
   private String gameId = "";
   @Column(name = "game_time")
   private String gameTime = "";
   private ReserveTeam homeTeam;
   @Column(name = "match_alias")
   private String matchAlias;
   @Column(name = "mid")
   private String matchId = "";
   @Column(name = "match_name")
   private String matchName = "";
   private ReserveTeam visitTeam;

   public ReserveMatch() {
      this.matchAlias = "";
      this.channels = new ArrayList<>();
   }

   public final ArrayList<ReserveChannel> getChannels() {
      return this.channels;
   }

   public final String getGameId() {
      return this.gameId;
   }

   public final String getGameTime() {
      return this.gameTime;
   }

   public final ReserveTeam getHomeTeam() {
      return this.homeTeam;
   }

   public final String getMatchAlias() {
      return this.matchAlias;
   }

   public final String getMatchId() {
      return this.matchId;
   }

   public final String getMatchName() {
      return this.matchName;
   }

   public final ReserveTeam getVisitTeam() {
      return this.visitTeam;
   }

   public final void setChannels(ArrayList<ReserveChannel> var1) {
      k.f(var1, "<set-?>");
      this.channels = var1;
   }

   public final void setGameId(String var1) {
      k.f(var1, "<set-?>");
      this.gameId = var1;
   }

   public final void setGameTime(String var1) {
      k.f(var1, "<set-?>");
      this.gameTime = var1;
   }

   public final void setHomeTeam(ReserveTeam var1) {
      this.homeTeam = var1;
   }

   public final void setMatchAlias(String var1) {
      k.f(var1, "<set-?>");
      this.matchAlias = var1;
   }

   public final void setMatchId(String var1) {
      k.f(var1, "<set-?>");
      this.matchId = var1;
   }

   public final void setMatchName(String var1) {
      k.f(var1, "<set-?>");
      this.matchName = var1;
   }

   public final void setVisitTeam(ReserveTeam var1) {
      this.visitTeam = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ReserveMatch(gameId='");
      var1.append(this.gameId);
      var1.append("', gameTime='");
      var1.append(this.gameTime);
      var1.append("', matchId='");
      var1.append(this.matchId);
      var1.append("', matchName='");
      var1.append(this.matchName);
      var1.append("',matchAlias='");
      var1.append(this.matchAlias);
      var1.append("', homeTeam=");
      var1.append(this.homeTeam);
      var1.append(", visitTeam=");
      var1.append(this.visitTeam);
      var1.append(", channels=");
      var1.append(this.channels);
      var1.append(')');
      return var1.toString();
   }
}
