package defpackage;

import java.text.DecimalFormat;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class qy9 {
    public static final Lazy a = a.b(new ue9(20));

    static {
        new DecimalFormat("#,###");
    }

    public static final String a(String str, String str2) {
        str2.getClass();
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return str2;
    }

    public static String b(String str) {
        return str == null ? "" : str;
    }
}
