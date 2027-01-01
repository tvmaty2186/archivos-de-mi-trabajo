package com.vungle.ads.internal.model;

import defpackage.d94;
import defpackage.ij6;
import defpackage.j18;
import defpackage.kl1;
import defpackage.qub;
import defpackage.y02;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h1 {

    @NotNull
    public static final g1 Companion = new g1();
    public final String a;
    public final String b;
    public final long c;
    public final String d;

    public /* synthetic */ h1(int i2, String str, String str2, long j, String str3) {
        if (15 != (i2 & 15)) {
            d94.R(i2, 15, f1.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
    }

    public static final void a(h1 h1Var, kl1 kl1Var, j18 j18Var) {
        h1Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        kl1Var.o(j18Var, 0, h1Var.a);
        kl1Var.o(j18Var, 1, h1Var.b);
        kl1Var.s(j18Var, 2, h1Var.c);
        kl1Var.o(j18Var, 3, h1Var.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return Intrinsics.b(this.a, h1Var.a) && Intrinsics.b(this.b, h1Var.b) && this.c == h1Var.c && Intrinsics.b(this.d, h1Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + y02.c(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("GDPR(consentStatus=");
        sbA.append(this.a);
        sbA.append(", consentSource=");
        sbA.append(this.b);
        sbA.append(", consentTimestamp=");
        sbA.append(this.c);
        sbA.append(", consentMessageVersion=");
        return ij6.i(')', this.d, sbA);
    }

    public h1(long j, String str, String str2, String str3) {
        qub.D(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
    }
}
