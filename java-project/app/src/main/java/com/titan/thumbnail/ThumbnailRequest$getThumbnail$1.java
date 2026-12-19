package com.titan.thumbnail;

import io.reactivex.functions.Consumer;

final class ThumbnailRequest$getThumbnail$1<T> implements Consumer<String> {
   final String $snapInfoUrl;

   ThumbnailRequest$getThumbnail$1(String var1) {
      this.$snapInfoUrl = var1;
   }

   public final void accept(String var1) {
      ThumbnailRequest.access$request(ThumbnailRequest.INSTANCE, this.$snapInfoUrl);
   }
}
