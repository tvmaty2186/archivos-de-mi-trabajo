package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import defpackage.gi5;
import defpackage.hi5;
import defpackage.jd0;
import defpackage.jx6;
import defpackage.o83;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final Executor a;
    public final hi5 b;
    public final a c = new a(this);
    public final gi5 d = new gi5(this, 0);
    public o83 e = null;
    public int f = 0;
    public JobScheduler$JobState g = JobScheduler$JobState.IDLE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f909h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f910i = 0;

    public c(Executor executor, hi5 hi5Var) {
        this.a = executor;
        this.b = hi5Var;
    }

    public static boolean d(o83 o83Var, int i2) {
        return jd0.a(i2) || jd0.l(i2, 4) || o83.p(o83Var);
    }

    public final void a(long j) {
        gi5 gi5Var = this.d;
        if (j <= 0) {
            gi5Var.run();
            return;
        }
        if (jx6.d == null) {
            jx6.d = Executors.newSingleThreadScheduledExecutor();
        }
        jx6.d.schedule(gi5Var, j, TimeUnit.MILLISECONDS);
    }

    public final void b() {
        long jMax;
        boolean z;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                if (this.g == JobScheduler$JobState.RUNNING_AND_PENDING) {
                    jMax = Math.max(this.f910i + 100, jUptimeMillis);
                    this.f909h = jUptimeMillis;
                    this.g = JobScheduler$JobState.QUEUED;
                    z = true;
                } else {
                    this.g = JobScheduler$JobState.IDLE;
                    jMax = 0;
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            a(jMax - jUptimeMillis);
        }
    }

    public final void c() {
        boolean z;
        long j;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                if (d(this.e, this.f)) {
                    int i2 = b.a[this.g.ordinal()];
                    if (i2 != 1) {
                        if (i2 == 3) {
                            this.g = JobScheduler$JobState.RUNNING_AND_PENDING;
                        }
                        j = 0;
                        z = false;
                    } else {
                        long jMax = Math.max(this.f910i + 100, jUptimeMillis);
                        this.f909h = jUptimeMillis;
                        this.g = JobScheduler$JobState.QUEUED;
                        z = true;
                        j = jMax;
                    }
                    if (z) {
                        a(j - jUptimeMillis);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e(o83 o83Var, int i2) {
        o83 o83Var2;
        if (!d(o83Var, i2)) {
            return false;
        }
        synchronized (this) {
            o83Var2 = this.e;
            this.e = o83.a(o83Var);
            this.f = i2;
        }
        o83.b(o83Var2);
        return true;
    }
}
