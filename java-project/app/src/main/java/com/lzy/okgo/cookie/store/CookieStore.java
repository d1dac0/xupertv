package com.lzy.okgo.cookie.store;

import java.util.List;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

public interface CookieStore {
   List<Cookie> getAllCookie();

   List<Cookie> getCookie(HttpUrl var1);

   List<Cookie> loadCookie(HttpUrl var1);

   boolean removeAllCookie();

   boolean removeCookie(HttpUrl var1);

   boolean removeCookie(HttpUrl var1, Cookie var2);

   void saveCookie(HttpUrl var1, List<Cookie> var2);

   void saveCookie(HttpUrl var1, Cookie var2);
}
