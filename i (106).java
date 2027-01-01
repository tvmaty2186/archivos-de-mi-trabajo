package com.vungle.ads.internal.model;

import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.h05;
import defpackage.hq0;
import defpackage.j18;
import defpackage.kl1;
import defpackage.ly;
import defpackage.qub;
import defpackage.uy9;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i {

    @NotNull
    public static final h Companion = new h();
    public final f0 A;
    public final Boolean B;
    public final Boolean C;
    public final Integer D;
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final Integer e;
    public final String f;
    public final Boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Boolean f2522h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2523i;
    public final String j;
    public final Integer k;
    public final Integer l;
    public final Map m;
    public final String n;
    public final String o;
    public final String p;
    public final List q;
    public final List r;
    public final z s;
    public final String t;
    public final v u;
    public final String v;
    public final String w;
    public final Integer x;
    public final Integer y;
    public final f z;

    public /* synthetic */ i(int i2, String str, String str2, String str3, Integer num, Integer num2, String str4, Boolean bool, Boolean bool2, String str5, String str6, Integer num3, Integer num4, Map map, String str7, String str8, String str9, List list, List list2, z zVar, String str10, v vVar, String str11, String str12, Integer num5, Integer num6, f fVar, f0 f0Var, Boolean bool3, Boolean bool4, Integer num7) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = num2;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = bool;
        }
        if ((i2 & 128) == 0) {
            this.f2522h = null;
        } else {
            this.f2522h = bool2;
        }
        if ((i2 & 256) == 0) {
            this.f2523i = null;
        } else {
            this.f2523i = str5;
        }
        if ((i2 & 512) == 0) {
            this.j = null;
        } else {
            this.j = str6;
        }
        if ((i2 & 1024) == 0) {
            this.k = null;
        } else {
            this.k = num3;
        }
        if ((i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) == 0) {
            this.l = null;
        } else {
            this.l = num4;
        }
        if ((i2 & 4096) == 0) {
            this.m = null;
        } else {
            this.m = map;
        }
        if ((i2 & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str7;
        }
        if ((i2 & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str8;
        }
        if ((32768 & i2) == 0) {
            this.p = null;
        } else {
            this.p = str9;
        }
        if ((65536 & i2) == 0) {
            this.q = null;
        } else {
            this.q = list;
        }
        if ((131072 & i2) == 0) {
            this.r = null;
        } else {
            this.r = list2;
        }
        if ((262144 & i2) == 0) {
            this.s = null;
        } else {
            this.s = zVar;
        }
        if ((524288 & i2) == 0) {
            this.t = null;
        } else {
            this.t = str10;
        }
        if ((1048576 & i2) == 0) {
            this.u = null;
        } else {
            this.u = vVar;
        }
        if ((2097152 & i2) == 0) {
            this.v = null;
        } else {
            this.v = str11;
        }
        if ((4194304 & i2) == 0) {
            this.w = null;
        } else {
            this.w = str12;
        }
        if ((8388608 & i2) == 0) {
            this.x = 0;
        } else {
            this.x = num5;
        }
        if ((16777216 & i2) == 0) {
            this.y = 0;
        } else {
            this.y = num6;
        }
        if ((33554432 & i2) == 0) {
            this.z = null;
        } else {
            this.z = fVar;
        }
        if ((67108864 & i2) == 0) {
            this.A = null;
        } else {
            this.A = f0Var;
        }
        this.B = (134217728 & i2) == 0 ? Boolean.FALSE : bool3;
        if ((268435456 & i2) == 0) {
            this.C = null;
        } else {
            this.C = bool4;
        }
        if ((i2 & 536870912) == 0) {
            this.D = 0;
        } else {
            this.D = num7;
        }
    }

    public static final void a(i iVar, kl1 kl1Var, j18 j18Var) {
        Integer num;
        Integer num2;
        Integer num3;
        iVar.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || iVar.a != null) {
            kl1Var.h(j18Var, 0, uy9.a, iVar.a);
        }
        if (kl1Var.z(j18Var) || iVar.b != null) {
            kl1Var.h(j18Var, 1, uy9.a, iVar.b);
        }
        if (kl1Var.z(j18Var) || iVar.c != null) {
            kl1Var.h(j18Var, 2, uy9.a, iVar.c);
        }
        if (kl1Var.z(j18Var) || iVar.d != null) {
            kl1Var.h(j18Var, 3, h05.a, iVar.d);
        }
        if (kl1Var.z(j18Var) || iVar.e != null) {
            kl1Var.h(j18Var, 4, h05.a, iVar.e);
        }
        if (kl1Var.z(j18Var) || iVar.f != null) {
            kl1Var.h(j18Var, 5, uy9.a, iVar.f);
        }
        if (kl1Var.z(j18Var) || iVar.g != null) {
            kl1Var.h(j18Var, 6, hq0.a, iVar.g);
        }
        if (kl1Var.z(j18Var) || iVar.f2522h != null) {
            kl1Var.h(j18Var, 7, hq0.a, iVar.f2522h);
        }
        if (kl1Var.z(j18Var) || iVar.f2523i != null) {
            kl1Var.h(j18Var, 8, uy9.a, iVar.f2523i);
        }
        if (kl1Var.z(j18Var) || iVar.j != null) {
            kl1Var.h(j18Var, 9, uy9.a, iVar.j);
        }
        if (kl1Var.z(j18Var) || iVar.k != null) {
            kl1Var.h(j18Var, 10, h05.a, iVar.k);
        }
        if (kl1Var.z(j18Var) || iVar.l != null) {
            kl1Var.h(j18Var, 11, h05.a, iVar.l);
        }
        if (kl1Var.z(j18Var) || iVar.m != null) {
            kl1Var.h(j18Var, 12, w.a, iVar.m);
        }
        if (kl1Var.z(j18Var) || iVar.n != null) {
            kl1Var.h(j18Var, 13, uy9.a, iVar.n);
        }
        if (kl1Var.z(j18Var) || iVar.o != null) {
            kl1Var.h(j18Var, 14, uy9.a, iVar.o);
        }
        if (kl1Var.z(j18Var) || iVar.p != null) {
            kl1Var.h(j18Var, 15, uy9.a, iVar.p);
        }
        if (kl1Var.z(j18Var) || iVar.q != null) {
            kl1Var.h(j18Var, 16, new ly(uy9.a, 0), iVar.q);
        }
        if (kl1Var.z(j18Var) || iVar.r != null) {
            kl1Var.h(j18Var, 17, new ly(uy9.a, 0), iVar.r);
        }
        if (kl1Var.z(j18Var) || iVar.s != null) {
            kl1Var.h(j18Var, 18, x.a, iVar.s);
        }
        if (kl1Var.z(j18Var) || iVar.t != null) {
            kl1Var.h(j18Var, 19, uy9.a, iVar.t);
        }
        if (kl1Var.z(j18Var) || iVar.u != null) {
            kl1Var.h(j18Var, 20, t.a, iVar.u);
        }
        if (kl1Var.z(j18Var) || iVar.v != null) {
            kl1Var.h(j18Var, 21, uy9.a, iVar.v);
        }
        if (kl1Var.z(j18Var) || iVar.w != null) {
            kl1Var.h(j18Var, 22, uy9.a, iVar.w);
        }
        if (kl1Var.z(j18Var) || (num3 = iVar.x) == null || num3.intValue() != 0) {
            kl1Var.h(j18Var, 23, h05.a, iVar.x);
        }
        if (kl1Var.z(j18Var) || (num2 = iVar.y) == null || num2.intValue() != 0) {
            kl1Var.h(j18Var, 24, h05.a, iVar.y);
        }
        if (kl1Var.z(j18Var) || iVar.z != null) {
            kl1Var.h(j18Var, 25, d.a, iVar.z);
        }
        if (kl1Var.z(j18Var) || iVar.A != null) {
            kl1Var.h(j18Var, 26, d0.a, iVar.A);
        }
        if (kl1Var.z(j18Var) || !Intrinsics.b(iVar.B, Boolean.FALSE)) {
            kl1Var.h(j18Var, 27, hq0.a, iVar.B);
        }
        if (kl1Var.z(j18Var) || iVar.C != null) {
            kl1Var.h(j18Var, 28, hq0.a, iVar.C);
        }
        if (kl1Var.z(j18Var) || (num = iVar.D) == null || num.intValue() != 0) {
            kl1Var.h(j18Var, 29, h05.a, iVar.D);
        }
    }

    public final Integer b() {
        return this.l;
    }

    public final Integer c() {
        return this.d;
    }

    public final String d() {
        return this.j;
    }

    public final List e() {
        return this.r;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.b(this.a, iVar.a) && Intrinsics.b(this.b, iVar.b) && Intrinsics.b(this.c, iVar.c) && Intrinsics.b(this.d, iVar.d) && Intrinsics.b(this.e, iVar.e) && Intrinsics.b(this.f, iVar.f) && Intrinsics.b(this.g, iVar.g) && Intrinsics.b(this.f2522h, iVar.f2522h) && Intrinsics.b(this.f2523i, iVar.f2523i) && Intrinsics.b(this.j, iVar.j) && Intrinsics.b(this.k, iVar.k) && Intrinsics.b(this.l, iVar.l) && Intrinsics.b(this.m, iVar.m) && Intrinsics.b(this.n, iVar.n) && Intrinsics.b(this.o, iVar.o) && Intrinsics.b(this.p, iVar.p) && Intrinsics.b(this.q, iVar.q) && Intrinsics.b(this.r, iVar.r) && Intrinsics.b(this.s, iVar.s) && Intrinsics.b(this.t, iVar.t) && Intrinsics.b(this.u, iVar.u) && Intrinsics.b(this.v, iVar.v) && Intrinsics.b(this.w, iVar.w) && Intrinsics.b(this.x, iVar.x) && Intrinsics.b(this.y, iVar.y) && Intrinsics.b(this.z, iVar.z) && Intrinsics.b(this.A, iVar.A) && Intrinsics.b(this.B, iVar.B) && Intrinsics.b(this.C, iVar.C) && Intrinsics.b(this.D, iVar.D);
    }

    public final Integer f() {
        return this.D;
    }

    public final Integer g() {
        return this.x;
    }

    public final Integer h() {
        return this.y;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.g;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f2522h;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str5 = this.f2523i;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.j;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num3 = this.k;
        int iHashCode11 = (iHashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.l;
        int iHashCode12 = (iHashCode11 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Map map = this.m;
        int iHashCode13 = (iHashCode12 + (map == null ? 0 : map.hashCode())) * 31;
        String str7 = this.n;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.o;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.p;
        int iHashCode16 = (iHashCode15 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List list = this.q;
        int iHashCode17 = (iHashCode16 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.r;
        int iHashCode18 = (iHashCode17 + (list2 == null ? 0 : list2.hashCode())) * 31;
        z zVar = this.s;
        int iHashCode19 = (iHashCode18 + (zVar == null ? 0 : zVar.hashCode())) * 31;
        String str10 = this.t;
        int iHashCode20 = (iHashCode19 + (str10 == null ? 0 : str10.hashCode())) * 31;
        v vVar = this.u;
        int iHashCode21 = (iHashCode20 + (vVar == null ? 0 : vVar.hashCode())) * 31;
        String str11 = this.v;
        int iHashCode22 = (iHashCode21 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.w;
        int iHashCode23 = (iHashCode22 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Integer num5 = this.x;
        int iHashCode24 = (iHashCode23 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.y;
        int iHashCode25 = (iHashCode24 + (num6 == null ? 0 : num6.hashCode())) * 31;
        f fVar = this.z;
        int iHashCode26 = (iHashCode25 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        f0 f0Var = this.A;
        int iHashCode27 = (iHashCode26 + (f0Var == null ? 0 : f0Var.hashCode())) * 31;
        Boolean bool3 = this.B;
        int iHashCode28 = (iHashCode27 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.C;
        int iHashCode29 = (iHashCode28 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Integer num7 = this.D;
        return iHashCode29 + (num7 != null ? num7.hashCode() : 0);
    }

    public final Integer i() {
        return this.k;
    }

    public final v j() {
        return this.u;
    }

    public final Map k() {
        return this.m;
    }

    public final Boolean l() {
        return this.B;
    }

    public final String m() {
        return this.n;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdUnit(id=");
        sb.append(this.a);
        sb.append(", adType=");
        sb.append(this.b);
        sb.append(", adSource=");
        sb.append(this.c);
        sb.append(", expiry=");
        sb.append(this.d);
        sb.append(", expiryDuration=");
        sb.append(this.e);
        sb.append(", deeplinkUrl=");
        sb.append(this.f);
        sb.append(", clickCoordinatesEnabled=");
        sb.append(this.g);
        sb.append(", adLoadOptimizationEnabled=");
        sb.append(this.f2522h);
        sb.append(", mediationName=");
        sb.append(this.f2523i);
        sb.append(", info=");
        sb.append(this.j);
        sb.append(", sleep=");
        sb.append(this.k);
        sb.append(", errorCode=");
        sb.append(this.l);
        sb.append(", tpat=");
        sb.append(this.m);
        sb.append(", vmURL=");
        sb.append(this.n);
        sb.append(", vmVersion=");
        sb.append(this.o);
        sb.append(", adMarketId=");
        sb.append(this.p);
        sb.append(", notification=");
        sb.append(this.q);
        sb.append(", loadAdUrls=");
        sb.append(this.r);
        sb.append(", viewAbility=");
        sb.append(this.s);
        sb.append(", templateType=");
        sb.append(this.t);
        sb.append(", templateSettings=");
        sb.append(this.u);
        sb.append(", creativeId=");
        sb.append(this.v);
        sb.append(", advAppId=");
        sb.append(this.w);
        sb.append(", showClose=");
        sb.append(this.x);
        sb.append(", showCloseIncentivized=");
        sb.append(this.y);
        sb.append(", adSizeInfo=");
        sb.append(this.z);
        sb.append(", webViewSettings=");
        sb.append(this.A);
        sb.append(", usePreloading=");
        sb.append(this.B);
        sb.append(", partialDownloadEnabled=");
        sb.append(this.C);
        sb.append(", maxDownloadRetryAttempts=");
        return qub.i(sb, this.D, ')');
    }

    public final String a() {
        return this.f;
    }
}
