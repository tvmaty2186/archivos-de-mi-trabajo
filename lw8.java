package defpackage;

import android.content.Context;
import java.util.HashMap;
import java.util.Locale;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class lw8 {
    public static final lw8 a = new lw8();
    public static final HashMap b = new HashMap();

    public static final int a(Context context, String str) {
        context.getClass();
        if (str == null || str.length() == 0) {
            return 0;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String strU = d.u(lowerCase, "-", "_", false);
        try {
            return Integer.parseInt(strU);
        } catch (NumberFormatException unused) {
            synchronized (a) {
                try {
                    HashMap map = b;
                    Integer num = (Integer) map.get(strU);
                    if (num != null) {
                        return num.intValue();
                    }
                    int identifier = context.getResources().getIdentifier(strU, "drawable", context.getPackageName());
                    map.put(strU, Integer.valueOf(identifier));
                    return identifier;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
