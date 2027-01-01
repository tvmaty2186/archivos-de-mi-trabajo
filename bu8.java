package defpackage;

import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bu8 {
    public static final g58 a = new g58("victor_report", 0);
    public static String b;

    public static String a() {
        String str = b;
        if (str == null || str.length() == 0) {
            String strE = a.e("report_install_id");
            b = strE;
            if (StringsKt.V(strE)) {
                strE = null;
            }
            String str2 = strE;
            if (str2 != null) {
                mb1.b(new tr(null, str2, null, 61, null, null, null));
            }
        }
        String str3 = b;
        return str3 == null ? "" : str3;
    }
}
