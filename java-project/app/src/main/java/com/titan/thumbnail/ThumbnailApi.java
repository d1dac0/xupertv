package com.titan.thumbnail;

import io.reactivex.Observable;
import mf.f;
import mf.k;
import mf.y;

public interface ThumbnailApi {
   @f
   @k("Cache-Control:no-store;Content-type:application/json;charset=utf-8")
   Observable<ThumbnailResult> getThumbnail(@y String var1);
}
