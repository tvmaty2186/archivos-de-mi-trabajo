package com.vungle.ads.internal.model;

import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.h05;
import defpackage.hq0;
import defpackage.ih4;
import defpackage.j18;
import defpackage.jl5;
import defpackage.kl1;
import defpackage.ly;
import defpackage.uy9;
import defpackage.v06;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w2 {

    @NotNull
    public static final c2 Companion = new c2();
    public final b2 a;
    public final f2 b;
    public final i2 c;
    public final s2 d;
    public final List e;
    public final v2 f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Boolean f2526h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Boolean f2527i;
    public final Integer j;
    public final Boolean k;
    public final Integer l;
    public final Boolean m;
    public final Boolean n;
    public final Boolean o;
    public Long p;
    public y1 q;
    public Boolean r;
    public final Boolean s;
    public final Map t;

    public /* synthetic */ w2(int i2, b2 b2Var, f2 f2Var, i2 i2Var, s2 s2Var, List list, v2 v2Var, String str, Boolean bool, Boolean bool2, Integer num, Boolean bool3, Integer num2, Boolean bool4, Boolean bool5, Boolean bool6, Long l, y1 y1Var, Boolean bool7, Boolean bool8, Map map) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = b2Var;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = f2Var;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = i2Var;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = s2Var;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = list;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = v2Var;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = str;
        }
        if ((i2 & 128) == 0) {
            this.f2526h = Boolean.TRUE;
        } else {
            this.f2526h = bool;
        }
        if ((i2 & 256) == 0) {
            this.f2527i = null;
        } else {
            this.f2527i = bool2;
        }
        if ((i2 & 512) == 0) {
            this.j = null;
        } else {
            this.j = num;
        }
        if ((i2 & 1024) == 0) {
            this.k = null;
        } else {
            this.k = bool3;
        }
        if ((i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) == 0) {
            this.l = null;
        } else {
            this.l = num2;
        }
        if ((i2 & 4096) == 0) {
            this.m = null;
        } else {
            this.m = bool4;
        }
        if ((i2 & 8192) == 0) {
            this.n = null;
        } else {
            this.n = bool5;
        }
        if ((i2 & 16384) == 0) {
            this.o = null;
        } else {
            this.o = bool6;
        }
        if ((32768 & i2) == 0) {
            this.p = null;
        } else {
            this.p = l;
        }
        if ((65536 & i2) == 0) {
            this.q = null;
        } else {
            this.q = y1Var;
        }
        if ((131072 & i2) == 0) {
            this.r = null;
        } else {
            this.r = bool7;
        }
        if ((262144 & i2) == 0) {
            this.s = null;
        } else {
            this.s = bool8;
        }
        if ((i2 & 524288) == 0) {
            this.t = null;
        } else {
            this.t = map;
        }
    }

    public static final void a(w2 w2Var, kl1 kl1Var, j18 j18Var) {
        w2Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || w2Var.a != null) {
            kl1Var.h(j18Var, 0, z1.a, w2Var.a);
        }
        if (kl1Var.z(j18Var) || w2Var.b != null) {
            kl1Var.h(j18Var, 1, d2.a, w2Var.b);
        }
        if (kl1Var.z(j18Var) || w2Var.c != null) {
            kl1Var.h(j18Var, 2, g2.a, w2Var.c);
        }
        if (kl1Var.z(j18Var) || w2Var.d != null) {
            kl1Var.h(j18Var, 3, q2.a, w2Var.d);
        }
        if (kl1Var.z(j18Var) || w2Var.e != null) {
            kl1Var.h(j18Var, 4, new ly(h3.a, 0), w2Var.e);
        }
        if (kl1Var.z(j18Var) || w2Var.f != null) {
            kl1Var.h(j18Var, 5, t2.a, w2Var.f);
        }
        if (kl1Var.z(j18Var) || w2Var.g != null) {
            kl1Var.h(j18Var, 6, uy9.a, w2Var.g);
        }
        if (kl1Var.z(j18Var) || !Intrinsics.b(w2Var.f2526h, Boolean.TRUE)) {
            kl1Var.h(j18Var, 7, hq0.a, w2Var.f2526h);
        }
        if (kl1Var.z(j18Var) || w2Var.f2527i != null) {
            kl1Var.h(j18Var, 8, hq0.a, w2Var.f2527i);
        }
        if (kl1Var.z(j18Var) || w2Var.j != null) {
            kl1Var.h(j18Var, 9, h05.a, w2Var.j);
        }
        if (kl1Var.z(j18Var) || w2Var.k != null) {
            kl1Var.h(j18Var, 10, hq0.a, w2Var.k);
        }
        if (kl1Var.z(j18Var) || w2Var.l != null) {
            kl1Var.h(j18Var, 11, h05.a, w2Var.l);
        }
        if (kl1Var.z(j18Var) || w2Var.m != null) {
            kl1Var.h(j18Var, 12, hq0.a, w2Var.m);
        }
        if (kl1Var.z(j18Var) || w2Var.n != null) {
            kl1Var.h(j18Var, 13, hq0.a, w2Var.n);
        }
        if (kl1Var.z(j18Var) || w2Var.o != null) {
            kl1Var.h(j18Var, 14, hq0.a, w2Var.o);
        }
        if (kl1Var.z(j18Var) || w2Var.p != null) {
            kl1Var.h(j18Var, 15, v06.a, w2Var.p);
        }
        if (kl1Var.z(j18Var) || w2Var.q != null) {
            kl1Var.h(j18Var, 16, w1.a, w2Var.q);
        }
        if (kl1Var.z(j18Var) || w2Var.r != null) {
            kl1Var.h(j18Var, 17, hq0.a, w2Var.r);
        }
        if (kl1Var.z(j18Var) || w2Var.s != null) {
            kl1Var.h(j18Var, 18, hq0.a, w2Var.s);
        }
        if (!kl1Var.z(j18Var) && w2Var.t == null) {
            return;
        }
        kl1Var.h(j18Var, 19, new ih4(uy9.a, h05.a, 1), w2Var.t);
    }

    public final f2 b() {
        return this.b;
    }

    public final i2 c() {
        return this.c;
    }

    public final List d() {
        return this.e;
    }

    public final Map e() {
        return this.t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w2)) {
            return false;
        }
        w2 w2Var = (w2) obj;
        return Intrinsics.b(this.a, w2Var.a) && Intrinsics.b(this.b, w2Var.b) && Intrinsics.b(this.c, w2Var.c) && Intrinsics.b(this.d, w2Var.d) && Intrinsics.b(this.e, w2Var.e) && Intrinsics.b(this.f, w2Var.f) && Intrinsics.b(this.g, w2Var.g) && Intrinsics.b(this.f2526h, w2Var.f2526h) && Intrinsics.b(this.f2527i, w2Var.f2527i) && Intrinsics.b(this.j, w2Var.j) && Intrinsics.b(this.k, w2Var.k) && Intrinsics.b(this.l, w2Var.l) && Intrinsics.b(this.m, w2Var.m) && Intrinsics.b(this.n, w2Var.n) && Intrinsics.b(this.o, w2Var.o) && Intrinsics.b(this.p, w2Var.p) && Intrinsics.b(this.q, w2Var.q) && Intrinsics.b(this.r, w2Var.r) && Intrinsics.b(this.s, w2Var.s) && Intrinsics.b(this.t, w2Var.t);
    }

    public final int hashCode() {
        b2 b2Var = this.a;
        int iHashCode = (b2Var == null ? 0 : b2Var.hashCode()) * 31;
        f2 f2Var = this.b;
        int iHashCode2 = (iHashCode + (f2Var == null ? 0 : f2Var.hashCode())) * 31;
        i2 i2Var = this.c;
        int iHashCode3 = (iHashCode2 + (i2Var == null ? 0 : i2Var.hashCode())) * 31;
        s2 s2Var = this.d;
        int iHashCode4 = (iHashCode3 + (s2Var == null ? 0 : s2Var.hashCode())) * 31;
        List list = this.e;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        v2 v2Var = this.f;
        int iHashCode6 = (iHashCode5 + (v2Var == null ? 0 : v2Var.hashCode())) * 31;
        String str = this.g;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f2526h;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f2527i;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.j;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool3 = this.k;
        int iHashCode11 = (iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num2 = this.l;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool4 = this.m;
        int iHashCode13 = (iHashCode12 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.n;
        int iHashCode14 = (iHashCode13 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.o;
        int iHashCode15 = (iHashCode14 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Long l = this.p;
        int iHashCode16 = (iHashCode15 + (l == null ? 0 : l.hashCode())) * 31;
        y1 y1Var = this.q;
        int iHashCode17 = (iHashCode16 + (y1Var == null ? 0 : y1Var.hashCode())) * 31;
        Boolean bool7 = this.r;
        int iHashCode18 = (iHashCode17 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.s;
        int iHashCode19 = (iHashCode18 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Map map = this.t;
        return iHashCode19 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConfigPayload(cleverCache=");
        sb.append(this.a);
        sb.append(", configSettings=");
        sb.append(this.b);
        sb.append(", endpoints=");
        sb.append(this.c);
        sb.append(", logMetricsSettings=");
        sb.append(this.d);
        sb.append(", placements=");
        sb.append(this.e);
        sb.append(", userPrivacy=");
        sb.append(this.f);
        sb.append(", configExtension=");
        sb.append(this.g);
        sb.append(", disableAdId=");
        sb.append(this.f2526h);
        sb.append(", isReportIncentivizedEnabled=");
        sb.append(this.f2527i);
        sb.append(", sessionTimeout=");
        sb.append(this.j);
        sb.append(", waitForConnectivityForTPAT=");
        sb.append(this.k);
        sb.append(", signalSessionTimeout=");
        sb.append(this.l);
        sb.append(", signalsDisabled=");
        sb.append(this.m);
        sb.append(", fpdEnabled=");
        sb.append(this.n);
        sb.append(", rtaDebugging=");
        sb.append(this.o);
        sb.append(", configLastValidatedTimestamp=");
        sb.append(this.p);
        sb.append(", autoRedirect=");
        sb.append(this.q);
        sb.append(", enableOT=");
        sb.append(this.r);
        sb.append(", prewarmWebView=");
        sb.append(this.s);
        sb.append(", vmTemplates=");
        return jl5.l(sb, this.t, ')');
    }

    public final String a() {
        return this.g;
    }
}
