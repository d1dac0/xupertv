package ud;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public final class KtUtil {
   public static boolean contains(CharSequence s, CharSequence sub, boolean ignoreCase) {
      if (s == null || sub == null) {
         return false;
      }
      String a = s.toString();
      String b = sub.toString();
      return ignoreCase ? a.toLowerCase().contains(b.toLowerCase()) : a.contains(b);
   }

   public static List split(CharSequence s, String[] delims, boolean ignoreCase, int limit) {
      ArrayList out = new ArrayList();
      if (s == null) {
         return out;
      }
      if (delims == null || delims.length == 0) {
         out.add(s.toString());
         return out;
      }
      StringBuilder re = new StringBuilder();
      for (int i = 0; i < delims.length; i++) {
         if (i > 0) {
            re.append('|');
         }
         re.append(Pattern.quote(delims[i]));
      }
      int flags = ignoreCase ? Pattern.CASE_INSENSITIVE : 0;
      String[] parts = s.toString().split(re.toString(), flags);
      for (String p : parts) {
         out.add(p);
      }
      return out;
   }
}
