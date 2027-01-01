package com.unity3d.coherence;

import android.content.Context;
import defpackage.iy4;
import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c {
    public static volatile c d;
    public final d a;
    public final iy4 b;
    public final long c;

    public c(Context context) {
        long jInit = CoherenceBridge.init(new Coherence(context, context.getSharedPreferences("com.unity3d.coherence.prefs", 0)), context, "0.2.0", 2);
        if (jInit == 0) {
            j2b.h("native initialization returned null (source=2)");
            throw null;
        }
        this.c = jInit;
        this.a = new d(this);
        this.b = new iy4(this);
        try {
            Thread thread = new Thread(new b(jInit), "udl-warm");
            thread.setDaemon(true);
            thread.start();
        } catch (Throwable unused) {
        }
    }
}
