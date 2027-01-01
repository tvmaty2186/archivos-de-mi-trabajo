package defpackage;

import java.util.Calendar;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class xs7 {
    public static final Lazy a = a.b(new r97(7));

    public static int a() {
        Calendar calendar = Calendar.getInstance();
        return calendar.get(5) + ((calendar.get(2) + 1) * 100) + (calendar.get(1) * 10000);
    }

    public static boolean b(int i2, String str, String str2) {
        str.getClass();
        String strC = c(i2, str, str2);
        Lazy lazy = a;
        int iIntValue = ((g58) lazy.getValue()).b(0, strC).intValue();
        if (iIntValue == a()) {
            return true;
        }
        if (iIntValue != 0) {
            ((g58) lazy.getValue()).h(0, strC);
        }
        return false;
    }

    public static String c(int i2, String str, String str2) {
        return "play_statistics_float_hidden_" + str.length() + ":" + str + str2.length() + ":" + str2 + ":" + i2;
    }
}
