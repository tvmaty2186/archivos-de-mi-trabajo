package defpackage;

import android.app.Application;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class mr {
    public final dq a;
    public final cs5 b;
    public volatile boolean c;
    public volatile boolean d;
    public boolean e;
    public final b0 f;

    public mr(Application application, dq dqVar) {
        this.a = dqVar;
        WeakHashMap weakHashMap = cs5.f2568i;
        this.b = l8c.t(application);
        this.f = new b0(this, 15);
    }
}
