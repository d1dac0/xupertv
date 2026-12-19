package com.request.bean;

public final class CouponQualificationEvent {
   private boolean isHasCouponQualification;

   public CouponQualificationEvent(boolean var1) {
      this.isHasCouponQualification = var1;
   }

   public final boolean isHasCouponQualification() {
      return this.isHasCouponQualification;
   }

   public final void setHasCouponQualification(boolean var1) {
      this.isHasCouponQualification = var1;
   }
}
