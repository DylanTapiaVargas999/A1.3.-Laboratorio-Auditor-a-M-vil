package g1;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
/* loaded from: classes.dex */
public final class c {

    /* loaded from: classes.dex */
    public static class a extends Exception {
    }

    public static String a(Context context, String str, String str2) {
        if (!str2.startsWith("DP")) {
            return null;
        }
        i.a aVar = new i.a(context);
        String a2 = aVar.a(str2.substring(2), i.a.c(str));
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmm", Locale.ENGLISH);
        String substring = a2.substring(0, 12);
        Date parse = simpleDateFormat.parse(substring);
        Calendar calendar = Calendar.getInstance();
        calendar.add(10, -3);
        if (!calendar.getTime().after(parse)) {
            return aVar.a(a2.substring(12), i.a.c(substring));
        }
        throw new a();
    }

    public static int b(String str) {
        if ("r".equals(str)) {
            return 268435456;
        }
        if (!"w".equals(str) && !"wt".equals(str)) {
            if ("wa".equals(str)) {
                return 704643072;
            }
            if ("rw".equals(str)) {
                return 939524096;
            }
            if ("rwt".equals(str)) {
                return 1006632960;
            }
            throw new IllegalArgumentException("Invalid mode: " + str);
        }
        return 738197504;
    }
}
