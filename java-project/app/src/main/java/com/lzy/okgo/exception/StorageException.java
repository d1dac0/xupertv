package com.lzy.okgo.exception;

public class StorageException extends Exception {
   private static final long serialVersionUID = 178946465L;

   public StorageException() {
   }

   public StorageException(String var1) {
      super(var1);
   }

   public StorageException(String var1, Throwable var2) {
      super(var1, var2);
   }

   public StorageException(Throwable var1) {
      super(var1);
   }

   public static StorageException NOT_AVAILABLE() {
      return new StorageException(
         "SDCard isn't available, please check SD card and permission: WRITE_EXTERNAL_STORAGE, and you must pay attention to Android6.0 RunTime Permissions!"
      );
   }
}
