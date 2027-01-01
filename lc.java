package defpackage;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lc {
    public static final lc c = new lc();
    public static final lc d = new lc();
    public static final lc e = new lc();
    public static final lc f = new lc();
    public static final lc g = new lc();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final lc f3552h = new lc();
    public final AtomicReference a = new AtomicReference(null);
    public final AtomicReference b = new AtomicReference(null);

    public final kc a() {
        kc kcVar = (kc) this.b.get();
        if (kcVar == null || SystemClock.elapsedRealtime() - kcVar.b >= 30000) {
            return null;
        }
        return kcVar;
    }

    public final kc b() {
        return (kc) this.a.get();
    }
}
