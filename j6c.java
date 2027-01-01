package defpackage;

import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j6c {
    public static final String a = Build.MANUFACTURER + Build.MODEL;

    public static String a(Context context, String str) {
        StringBuilder sbN = js1.n(str);
        sbN.append(a);
        return gf8.H(gf8.a(context), "hw_info_".concat(sbN.toString()));
    }

    public static void b(Context context, String str, String str2) {
        StringBuilder sbN = js1.n(str);
        sbN.append(a);
        gf8.L(gf8.a(context), "hw_info_".concat(sbN.toString()), str2);
    }
}
