package defpackage;

import com.appsflyer.AppsFlyerProperties;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class kv0 {
    public static final ThreadLocal a = new ThreadLocal();
    public static final Class b;
    public static final long c;

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    static {
        Class<?> cls;
        long jM;
        try {
            cls = Class.forName("java.io.FileOutputStream");
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        b = cls;
        if (cls != null) {
            try {
                if (bwa.e) {
                    jM = bwa.c.m(cls.getDeclaredField(AppsFlyerProperties.CHANNEL));
                } else {
                    jM = -1;
                }
            } catch (Throwable unused2) {
            }
        } else {
            jM = -1;
        }
        c = jM;
    }
}
