package com.lzy.okgo.model;

public interface Priority {
   int BG_LOW = Integer.MIN_VALUE;
   int BG_NORMAL = -1000;
   int BG_TOP = -100;
   int DEFAULT = 0;
   int UI_LOW = 100;
   int UI_NORMAL = 1000;
   int UI_TOP = Integer.MAX_VALUE;
}
