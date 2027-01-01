package com.vungle.ads.internal.signals;

import defpackage.d94;
import defpackage.j18;
import defpackage.js1;
import defpackage.kl1;
import defpackage.uy9;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m {

    @NotNull
    public static final l Companion = new l();
    public final Long a;
    public final long b;
    public String c;
    public final long d;
    public String e;
    public long f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2551h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f2552i;

    public /* synthetic */ m(int i2, String str, long j, String str2, long j2, int i3) {
        if (2 != (i2 & 2)) {
            d94.R(i2, 2, k.a.getDescriptor());
            throw null;
        }
        this.a = 0L;
        this.b = 0L;
        if ((i2 & 1) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        this.d = j;
        if ((i2 & 4) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i2 & 8) == 0) {
            this.f = 0L;
        } else {
            this.f = j2;
        }
        if ((i2 & 16) == 0) {
            this.g = 0;
        } else {
            this.g = i3;
        }
        this.f2551h = 0L;
        this.f2552i = 0L;
        this.d = a(0L, 0L);
    }

    public static final void a(m mVar, kl1 kl1Var, j18 j18Var) {
        mVar.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || mVar.c != null) {
            kl1Var.h(j18Var, 0, uy9.a, mVar.c);
        }
        kl1Var.s(j18Var, 1, mVar.d);
        if (kl1Var.z(j18Var) || mVar.e != null) {
            kl1Var.h(j18Var, 2, uy9.a, mVar.e);
        }
        if (kl1Var.z(j18Var) || mVar.f != 0) {
            kl1Var.s(j18Var, 3, mVar.f);
        }
        if (!kl1Var.z(j18Var) && mVar.g == 0) {
            return;
        }
        kl1Var.C(4, mVar.g, j18Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.b(this.a, mVar.a) && this.b == mVar.b;
    }

    public final int hashCode() {
        Long l = this.a;
        return Long.hashCode(this.b) + ((l == null ? 0 : l.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("SignaledAd(lastAdLoadTime=");
        sbA.append(this.a);
        sbA.append(", loadAdTime=");
        return js1.j(sbA, this.b, ')');
    }

    public m(Long l, long j) {
        this.a = l;
        this.b = j;
        this.d = a(l, j);
    }

    public final void a(String str) {
        this.e = str;
    }

    public final void a(int i2) {
        this.g = i2;
    }

    public final void a(long j) {
        this.f2551h = j;
    }

    public static long a(Long l, long j) {
        if (l == null) {
            return -1L;
        }
        long jLongValue = j - l.longValue();
        if (jLongValue < 0) {
            return -1L;
        }
        return jLongValue;
    }
}
