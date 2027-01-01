package defpackage;

import android.hardware.SensorManager;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class hc1 {
    public static SensorManager c;
    public static o9b d;
    public static String e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile boolean f2929h;
    public static final hc1 a = new hc1();
    public static final p9b b = new p9b();
    public static final AtomicBoolean f = new AtomicBoolean(true);
    public static final AtomicBoolean g = new AtomicBoolean(false);

    public static final String a() {
        if (st1.a.contains(hc1.class)) {
            return null;
        }
        try {
            if (e == null) {
                e = UUID.randomUUID().toString();
            }
            String str = e;
            str.getClass();
            return str;
        } catch (Throwable th) {
            st1.a(hc1.class, th);
            return null;
        }
    }
}
