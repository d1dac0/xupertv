import os, re

base = r"C:\Users\diema\AppData\Local\Temp\opencode\vf-work"

def rw(rel, fn):
    p = os.path.join(base, rel)
    t = open(p, encoding="utf-8", errors="replace").read()
    t2 = fn(t)
    if t2 != t:
        open(p, "w", encoding="utf-8", newline="\n").write(t2)
        print("fixed", rel)
    else:
        print("unchanged", rel)

# 1. interface constant init
def fix_core_b(t):
    return """package androidx.core.widget;

import android.os.Build.VERSION;

public interface b {
   boolean P = VERSION.SDK_INT >= 27;
}
"""
rw(r"androidx\core\widget\b.java", fix_core_b)

# 2. umeng process a interface
def fix_process_a(t):
    return """package com.umeng.analytics.process;

import com.umeng.analytics.pro.bd;

interface a {
   String a = bd.b().b("subp");
   String b = "id";
   String c = bd.b().b("subua");
   String d = ".db";
   String e = c + "%s" + ".db";
   int f = 1;
   int g = 1;
   String h = "_main_";
}
"""
rw(r"com\umeng\analytics\process\a.java", fix_process_a)

# 3. bad inner class reference
rw(r"androidx\lifecycle\LiveData$LifecycleBoundObserver.java",
   lambda t: t.replace("extends LiveData.androidx/lifecycle/LiveData$c", "extends LiveData$c"))

# 4. enhanced for with existing var
def fix_glide(t):
    old = """      for (var2 : this.c.d(var1, var2)) {
         for (Class var6 : this.f.b(var2, var3)) {
            var4.add(new l1.i(var1, var2, var6, this.c.b(var1, var2), this.f.a(var2, var6), this.j));
         }
      }"""
    new = """      for (Class var5 : this.c.d(var1, var2)) {
         for (Class var6 : this.f.b(var5, var3)) {
            var4.add(new l1.i(var1, var5, var6, this.c.b(var1, var5), this.f.a(var5, var6), this.j));
         }
      }"""
    return t.replace(old, new)
rw(r"com\bumptech\glide\i.java", fix_glide)

# 5. Gender enum restore
gender = """package com.umeng.analytics;

import java.util.Locale;

public enum Gender {
   Male(1) {
      @Override
      public String toString() {
         return String.format(Locale.US, "Male:%d", this.value);
      }
   },
   Female(2) {
      @Override
      public String toString() {
         return String.format(Locale.US, "Female:%d", this.value);
      }
   },
   Unknown(0) {
      @Override
      public String toString() {
         return String.format(Locale.US, "Unknown:%d", this.value);
      }
   };

   public int value;

   Gender(int var3) {
      this.value = var3;
   }

   public static Gender getGender(int var0) {
      Gender var1;
      if (var0 != 1) {
         if (var0 != 2) {
            var1 = Unknown;
         } else {
            var1 = Female;
         }
      } else {
         var1 = Male;
      }

      return var1;
   }

   public static com.umeng.commonsdk.statistics.proto.Gender transGender(Gender var0) {
      int var1 = Gender$4.a[var0.ordinal()];
      if (var1 != 1) {
         return var1 != 2 ? com.umeng.commonsdk.statistics.proto.Gender.UNKNOWN : com.umeng.commonsdk.statistics.proto.Gender.FEMALE;
      } else {
         return com.umeng.commonsdk.statistics.proto.Gender.MALE;
      }
   }

   public int value() {
      return this.value;
   }
}
"""
p = os.path.join(base, r"com\umeng\analytics\Gender.java")
open(p, "w", encoding="utf-8", newline="\n").write(gender)
print("rewrote Gender.java")
for n in ["Gender$1.java", "Gender$2.java", "Gender$3.java"]:
    fp = os.path.join(base, "com", "umeng", "analytics", n)
    if os.path.exists(fp):
        os.remove(fp)
        print("removed", n)
