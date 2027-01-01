package com.vungle.ads.internal.model;

import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.h05;
import defpackage.ij6;
import defpackage.j18;
import defpackage.js1;
import defpackage.kl1;
import defpackage.uy9;
import defpackage.v06;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b3 {

    @NotNull
    public static final a3 Companion = new a3();
    public boolean a;
    public String b;
    public Integer c;
    public float d;
    public String e;
    public int f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2518h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2519i;
    public String j;
    public String k;
    public float l;
    public int m;
    public boolean n;
    public int o;
    public boolean p;
    public String q;
    public String r;
    public Long s;
    public Long t;
    public Long u;
    public Long v;
    public String w;

    public /* synthetic */ b3(int i2, boolean z, String str, Integer num, float f, String str2, int i3, String str3, String str4, String str5, String str6, String str7, float f2, int i4, boolean z2, int i5, boolean z3, String str8, String str9, Long l, Long l2, Long l3, Long l4, String str10) {
        if ((i2 & 1) == 0) {
            this.a = false;
        } else {
            this.a = z;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
        if ((i2 & 8) == 0) {
            this.d = 0.0f;
        } else {
            this.d = f;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i2 & 32) == 0) {
            this.f = 0;
        } else {
            this.f = i3;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = str3;
        }
        if ((i2 & 128) == 0) {
            this.f2518h = null;
        } else {
            this.f2518h = str4;
        }
        if ((i2 & 256) == 0) {
            this.f2519i = null;
        } else {
            this.f2519i = str5;
        }
        if ((i2 & 512) == 0) {
            this.j = null;
        } else {
            this.j = str6;
        }
        if ((i2 & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str7;
        }
        if ((i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) == 0) {
            this.l = 0.0f;
        } else {
            this.l = f2;
        }
        if ((i2 & 4096) == 0) {
            this.m = 1;
        } else {
            this.m = i4;
        }
        if ((i2 & 8192) == 0) {
            this.n = false;
        } else {
            this.n = z2;
        }
        if ((i2 & 16384) == 0) {
            this.o = 1;
        } else {
            this.o = i5;
        }
        if ((32768 & i2) == 0) {
            this.p = false;
        } else {
            this.p = z3;
        }
        if ((65536 & i2) == 0) {
            this.q = null;
        } else {
            this.q = str8;
        }
        if ((131072 & i2) == 0) {
            this.r = null;
        } else {
            this.r = str9;
        }
        if ((262144 & i2) == 0) {
            this.s = null;
        } else {
            this.s = l;
        }
        if ((524288 & i2) == 0) {
            this.t = null;
        } else {
            this.t = l2;
        }
        if ((1048576 & i2) == 0) {
            this.u = null;
        } else {
            this.u = l3;
        }
        if ((2097152 & i2) == 0) {
            this.v = null;
        } else {
            this.v = l4;
        }
        if ((i2 & 4194304) == 0) {
            this.w = null;
        } else {
            this.w = str10;
        }
    }

    public static final void a(b3 b3Var, kl1 kl1Var, j18 j18Var) {
        Float fValueOf = Float.valueOf(0.0f);
        b3Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || b3Var.a) {
            kl1Var.n(j18Var, 0, b3Var.a);
        }
        if (kl1Var.z(j18Var) || b3Var.b != null) {
            kl1Var.h(j18Var, 1, uy9.a, b3Var.b);
        }
        if (kl1Var.z(j18Var) || b3Var.c != null) {
            kl1Var.h(j18Var, 2, h05.a, b3Var.c);
        }
        if (kl1Var.z(j18Var) || !Float.valueOf(b3Var.d).equals(fValueOf)) {
            kl1Var.B(j18Var, 3, b3Var.d);
        }
        if (kl1Var.z(j18Var) || b3Var.e != null) {
            kl1Var.h(j18Var, 4, uy9.a, b3Var.e);
        }
        if (kl1Var.z(j18Var) || b3Var.f != 0) {
            kl1Var.C(5, b3Var.f, j18Var);
        }
        if (kl1Var.z(j18Var) || b3Var.g != null) {
            kl1Var.h(j18Var, 6, uy9.a, b3Var.g);
        }
        if (kl1Var.z(j18Var) || b3Var.f2518h != null) {
            kl1Var.h(j18Var, 7, uy9.a, b3Var.f2518h);
        }
        if (kl1Var.z(j18Var) || b3Var.f2519i != null) {
            kl1Var.h(j18Var, 8, uy9.a, b3Var.f2519i);
        }
        if (kl1Var.z(j18Var) || b3Var.j != null) {
            kl1Var.h(j18Var, 9, uy9.a, b3Var.j);
        }
        if (kl1Var.z(j18Var) || b3Var.k != null) {
            kl1Var.h(j18Var, 10, uy9.a, b3Var.k);
        }
        if (kl1Var.z(j18Var) || !Float.valueOf(b3Var.l).equals(fValueOf)) {
            kl1Var.B(j18Var, 11, b3Var.l);
        }
        if (kl1Var.z(j18Var) || b3Var.m != 1) {
            kl1Var.C(12, b3Var.m, j18Var);
        }
        if (kl1Var.z(j18Var) || b3Var.n) {
            kl1Var.n(j18Var, 13, b3Var.n);
        }
        if (kl1Var.z(j18Var) || b3Var.o != 1) {
            kl1Var.C(14, b3Var.o, j18Var);
        }
        if (kl1Var.z(j18Var) || b3Var.p) {
            kl1Var.n(j18Var, 15, b3Var.p);
        }
        if (kl1Var.z(j18Var) || b3Var.q != null) {
            kl1Var.h(j18Var, 16, uy9.a, b3Var.q);
        }
        if (kl1Var.z(j18Var) || b3Var.r != null) {
            kl1Var.h(j18Var, 17, uy9.a, b3Var.r);
        }
        if (kl1Var.z(j18Var) || b3Var.s != null) {
            kl1Var.h(j18Var, 18, v06.a, b3Var.s);
        }
        if (kl1Var.z(j18Var) || b3Var.t != null) {
            kl1Var.h(j18Var, 19, v06.a, b3Var.t);
        }
        if (kl1Var.z(j18Var) || b3Var.u != null) {
            kl1Var.h(j18Var, 20, v06.a, b3Var.u);
        }
        if (kl1Var.z(j18Var) || b3Var.v != null) {
            kl1Var.h(j18Var, 21, v06.a, b3Var.v);
        }
        if (!kl1Var.z(j18Var) && b3Var.w == null) {
            return;
        }
        kl1Var.h(j18Var, 22, uy9.a, b3Var.w);
    }

    public final void b(String str) {
        this.b = str;
    }

    public final void c(String str) {
        this.e = str;
    }

    public final void d(String str) {
        this.g = str;
    }

    public final void e(String str) {
        this.f2518h = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b3)) {
            return false;
        }
        b3 b3Var = (b3) obj;
        return this.a == b3Var.a && Intrinsics.b(this.b, b3Var.b) && Intrinsics.b(this.c, b3Var.c) && Float.valueOf(this.d).equals(Float.valueOf(b3Var.d)) && Intrinsics.b(this.e, b3Var.e) && this.f == b3Var.f && Intrinsics.b(this.g, b3Var.g) && Intrinsics.b(this.f2518h, b3Var.f2518h) && Intrinsics.b(this.f2519i, b3Var.f2519i) && Intrinsics.b(this.j, b3Var.j) && Intrinsics.b(this.k, b3Var.k) && Float.valueOf(this.l).equals(Float.valueOf(b3Var.l)) && this.m == b3Var.m && this.n == b3Var.n && this.o == b3Var.o && this.p == b3Var.p && Intrinsics.b(this.q, b3Var.q) && Intrinsics.b(this.r, b3Var.r) && Intrinsics.b(this.s, b3Var.s) && Intrinsics.b(this.t, b3Var.t) && Intrinsics.b(this.u, b3Var.u) && Intrinsics.b(this.v, b3Var.v) && Intrinsics.b(this.w, b3Var.w);
    }

    public final void f(String str) {
        this.q = str;
    }

    public final void g(String str) {
        this.w = str;
    }

    public final void h(String str) {
        this.j = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r3v29, types: [int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v41 */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i2 = r0 * 31;
        String str = this.b;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iA = js1.a(this.d, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31);
        String str2 = this.e;
        int iD = ij6.d(this.f, (iA + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.g;
        int iHashCode2 = (iD + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f2518h;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f2519i;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.j;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.k;
        int iD2 = ij6.d(this.m, js1.a(this.l, (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31, 31), 31);
        boolean z2 = this.n;
        ?? r3 = z2;
        if (z2) {
            r3 = 1;
        }
        int iD3 = ij6.d(this.o, (iD2 + r3) * 31, 31);
        boolean z3 = this.p;
        int i3 = (iD3 + (z3 ? 1 : z3)) * 31;
        String str8 = this.q;
        int iHashCode6 = (i3 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.r;
        int iHashCode7 = (iHashCode6 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Long l = this.s;
        int iHashCode8 = (iHashCode7 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.t;
        int iHashCode9 = (iHashCode8 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.u;
        int iHashCode10 = (iHashCode9 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.v;
        int iHashCode11 = (iHashCode10 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str10 = this.w;
        return iHashCode11 + (str10 != null ? str10.hashCode() : 0);
    }

    public final void i(String str) {
        this.f2519i = str;
    }

    public final void j(String str) {
        this.k = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VungleExt(isGooglePlayServicesAvailable=");
        sb.append(this.a);
        sb.append(", appSetId=");
        sb.append(this.b);
        sb.append(", appSetIdScope=");
        sb.append(this.c);
        sb.append(", batteryLevel=");
        sb.append(this.d);
        sb.append(", batteryState=");
        sb.append(this.e);
        sb.append(", batterySaverEnabled=");
        sb.append(this.f);
        sb.append(", connectionType=");
        sb.append(this.g);
        sb.append(", connectionTypeDetail=");
        sb.append(this.f2518h);
        sb.append(", locale=");
        sb.append(this.f2519i);
        sb.append(", language=");
        sb.append(this.j);
        sb.append(", timeZone=");
        sb.append(this.k);
        sb.append(", volumeLevel=");
        sb.append(this.l);
        sb.append(", soundEnabled=");
        sb.append(this.m);
        sb.append(", isTv=");
        sb.append(this.n);
        sb.append(", sdCardAvailable=");
        sb.append(this.o);
        sb.append(", isSideloadEnabled=");
        sb.append(this.p);
        sb.append(", gaid=");
        sb.append(this.q);
        sb.append(", amazonAdvertisingId=");
        sb.append(this.r);
        sb.append(", sit=");
        sb.append(this.s);
        sb.append(", oit=");
        sb.append(this.t);
        sb.append(", ort=");
        sb.append(this.u);
        sb.append(", obt=");
        sb.append(this.v);
        sb.append(", gpVersion=");
        return ij6.i(')', this.w, sb);
    }

    public final void b(float f) {
        this.l = f;
    }

    public final void c(int i2) {
        this.m = i2;
    }

    public final void d(Long l) {
        this.s = l;
    }

    public final void b(boolean z) {
        this.n = z;
    }

    public final void c(Long l) {
        this.u = l;
    }

    public final void b(int i2) {
        this.o = i2;
    }

    public final void b(Long l) {
        this.t = l;
    }

    public b3(boolean z, String str, Integer num, float f, String str2, int i2, String str3, String str4, String str5, String str6, String str7, float f2, int i3, boolean z2, int i4, boolean z3, String str8, String str9, Long l, Long l2, Long l3, Long l4, String str10) {
        this.a = z;
        this.b = str;
        this.c = num;
        this.d = f;
        this.e = str2;
        this.f = i2;
        this.g = str3;
        this.f2518h = str4;
        this.f2519i = str5;
        this.j = str6;
        this.k = str7;
        this.l = f2;
        this.m = i3;
        this.n = z2;
        this.o = i4;
        this.p = z3;
        this.q = str8;
        this.r = str9;
        this.s = l;
        this.t = l2;
        this.u = l3;
        this.v = l4;
        this.w = str10;
    }

    public /* synthetic */ b3() {
        this(false, null, null, 0.0f, null, 0, null, null, null, null, null, 0.0f, 1, false, 1, false, null, null, null, null, null, null, null);
    }

    public final void a(boolean z) {
        this.a = z;
    }

    public final void a(Integer num) {
        this.c = num;
    }

    public final void a(float f) {
        this.d = f;
    }

    public final void a(int i2) {
        this.f = i2;
    }

    public final void a() {
        this.p = false;
    }

    public final void a(String str) {
        this.r = str;
    }

    public final void a(Long l) {
        this.v = l;
    }
}
