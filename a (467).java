package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import defpackage.o83;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Runnable {
    public final /* synthetic */ c a;

    public a(c cVar) {
        this.a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o83 o83Var;
        int i2;
        c cVar = this.a;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (cVar) {
            o83Var = cVar.e;
            i2 = cVar.f;
            cVar.e = null;
            cVar.f = 0;
            cVar.g = JobScheduler$JobState.RUNNING;
            cVar.f910i = jUptimeMillis;
        }
        try {
            if (c.d(o83Var, i2)) {
                cVar.b.I(o83Var, i2);
            }
        } finally {
            o83.b(o83Var);
            cVar.b();
        }
    }
}
