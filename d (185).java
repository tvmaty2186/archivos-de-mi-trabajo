package com.vungle.ads.internal.network;

import defpackage.d94;
import defpackage.ih4;
import defpackage.ij6;
import defpackage.j18;
import defpackage.kl1;
import defpackage.uy9;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d {

    @NotNull
    public static final c Companion = new c();
    public final g a;
    public final Map b;
    public final String c;
    public int d;
    public int e;
    public String f;

    public /* synthetic */ d(int i2, g gVar, Map map, String str, int i3, int i4, String str2) {
        if (16 != (i2 & 16)) {
            d94.R(i2, 16, b.a.getDescriptor());
            throw null;
        }
        this.a = (i2 & 1) == 0 ? g.GET : gVar;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = map;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i2 & 8) == 0) {
            this.d = 0;
        } else {
            this.d = i3;
        }
        this.e = i4;
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = str2;
        }
    }

    public static final void a(d dVar, kl1 kl1Var, j18 j18Var) {
        dVar.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || dVar.a != g.GET) {
            kl1Var.e(j18Var, 0, e.a, dVar.a);
        }
        if (kl1Var.z(j18Var) || dVar.b != null) {
            uy9 uy9Var = uy9.a;
            kl1Var.h(j18Var, 1, new ih4(uy9Var, uy9Var, 1), dVar.b);
        }
        if (kl1Var.z(j18Var) || dVar.c != null) {
            kl1Var.h(j18Var, 2, uy9.a, dVar.c);
        }
        if (kl1Var.z(j18Var) || dVar.d != 0) {
            kl1Var.C(3, dVar.d, j18Var);
        }
        kl1Var.C(4, dVar.e, j18Var);
        if (!kl1Var.z(j18Var) && dVar.f == null) {
            return;
        }
        kl1Var.h(j18Var, 5, uy9.a, dVar.f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && Intrinsics.b(this.b, dVar.b) && Intrinsics.b(this.c, dVar.c) && this.d == dVar.d && this.e == dVar.e && Intrinsics.b(this.f, dVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Map map = this.b;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.c;
        int iD = ij6.d(this.e, ij6.d(this.d, (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.f;
        return iD + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("FailedTpat(method=");
        sbA.append(this.a);
        sbA.append(", headers=");
        sbA.append(this.b);
        sbA.append(", body=");
        sbA.append(this.c);
        sbA.append(", retryAttempt=");
        sbA.append(this.d);
        sbA.append(", retryCount=");
        sbA.append(this.e);
        sbA.append(", tpatKey=");
        return ij6.i(')', this.f, sbA);
    }

    public d(g gVar, Map map, String str, int i2, int i3, String str2) {
        gVar.getClass();
        this.a = gVar;
        this.b = map;
        this.c = str;
        this.d = i2;
        this.e = i3;
        this.f = str2;
    }

    public static d a(d dVar, int i2) {
        g gVar = dVar.a;
        Map map = dVar.b;
        String str = dVar.c;
        int i3 = dVar.e;
        String str2 = dVar.f;
        gVar.getClass();
        return new d(gVar, map, str, i2, i3, str2);
    }

    public final int a() {
        return this.d;
    }
}
