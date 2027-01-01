package defpackage;

import java.lang.reflect.Type;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class rd8 {
    public static final Type a = new qd8().getType();

    public static LinkedHashMap a(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (LinkedHashMap) qc4.a.fromJson(str, a);
        } catch (Exception unused) {
            return null;
        }
    }
}
