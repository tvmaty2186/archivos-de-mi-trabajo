package com.mbridge.msdk.config.dynamic.utils;

import android.os.Handler;
import android.os.Looper;
import defpackage.iub;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class f {
    private final Handler a;
    private final long b;
    private final boolean c;
    private final boolean d;
    private final Runnable e;
    private long f;
    private boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f1286h;

    public f(long j, boolean z, boolean z2, Runnable runnable) {
        this.a = new Handler(Looper.getMainLooper());
        this.f = 0L;
        this.g = false;
        this.f1286h = new iub(this, 18);
        this.b = j <= 0 ? 100L : j;
        this.c = z;
        this.d = z2;
        this.e = runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b() {
        if (this.g) {
            a(System.currentTimeMillis());
            this.g = false;
        }
    }

    public void a() {
        this.a.removeCallbacks(this.f1286h);
        this.g = false;
    }

    public synchronized void c() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.c) {
                long j = this.f;
                if (j != 0) {
                    if (jCurrentTimeMillis - j >= this.b) {
                    }
                }
                a(jCurrentTimeMillis);
                this.g = false;
                return;
            }
            this.g = true;
            long j2 = this.f;
            long j3 = this.b;
            if (j2 != 0) {
                j3 -= jCurrentTimeMillis - j2;
            }
            if (j3 <= 0) {
                j3 = this.b;
            }
            this.a.removeCallbacks(this.f1286h);
            this.a.postDelayed(this.f1286h, j3);
        } catch (Throwable th) {
            throw th;
        }
    }

    private void a(long j) {
        this.f = j;
        Runnable runnable = this.e;
        if (runnable != null) {
            runnable.run();
        }
    }

    public f(Runnable runnable) {
        this(100L, true, true, runnable);
    }
}
