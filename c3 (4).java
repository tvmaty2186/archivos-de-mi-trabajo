package com.vungle.ads.internal.model;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.d94;
import defpackage.h05;
import defpackage.ij6;
import defpackage.j18;
import defpackage.kl1;
import defpackage.uy9;
import defpackage.y02;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c3 {

    @NotNull
    public static final y2 Companion = new y2();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2520h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2521i;
    public Integer j;
    public b3 k;

    public /* synthetic */ c3(int i2, String str, String str2, String str3, String str4, String str5, int i3, int i4, String str6, String str7, Integer num, b3 b3Var) {
        if (119 != (i2 & Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE)) {
            d94.R(i2, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, x2.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        this.e = str5;
        this.f = i3;
        this.g = i4;
        if ((i2 & 128) == 0) {
            this.f2520h = null;
        } else {
            this.f2520h = str6;
        }
        if ((i2 & 256) == 0) {
            this.f2521i = null;
        } else {
            this.f2521i = str7;
        }
        if ((i2 & 512) == 0) {
            this.j = null;
        } else {
            this.j = num;
        }
        if ((i2 & 1024) == 0) {
            this.k = null;
        } else {
            this.k = b3Var;
        }
    }

    public static final void a(c3 c3Var, kl1 kl1Var, j18 j18Var) {
        c3Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        kl1Var.o(j18Var, 0, c3Var.a);
        kl1Var.o(j18Var, 1, c3Var.b);
        kl1Var.o(j18Var, 2, c3Var.c);
        if (kl1Var.z(j18Var) || c3Var.d != null) {
            kl1Var.h(j18Var, 3, uy9.a, c3Var.d);
        }
        kl1Var.o(j18Var, 4, c3Var.e);
        kl1Var.C(5, c3Var.f, j18Var);
        kl1Var.C(6, c3Var.g, j18Var);
        if (kl1Var.z(j18Var) || c3Var.f2520h != null) {
            kl1Var.h(j18Var, 7, uy9.a, c3Var.f2520h);
        }
        if (kl1Var.z(j18Var) || c3Var.f2521i != null) {
            kl1Var.h(j18Var, 8, uy9.a, c3Var.f2521i);
        }
        if (kl1Var.z(j18Var) || c3Var.j != null) {
            kl1Var.h(j18Var, 9, h05.a, c3Var.j);
        }
        if (!kl1Var.z(j18Var) && c3Var.k == null) {
            return;
        }
        kl1Var.h(j18Var, 10, z2.a, c3Var.k);
    }

    public final void b(int i2) {
        this.f = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c3)) {
            return false;
        }
        c3 c3Var = (c3) obj;
        return Intrinsics.b(this.a, c3Var.a) && Intrinsics.b(this.b, c3Var.b) && Intrinsics.b(this.c, c3Var.c) && Intrinsics.b(this.d, c3Var.d) && Intrinsics.b(this.e, c3Var.e) && this.f == c3Var.f && this.g == c3Var.g && Intrinsics.b(this.f2520h, c3Var.f2520h) && Intrinsics.b(this.f2521i, c3Var.f2521i) && Intrinsics.b(this.j, c3Var.j) && Intrinsics.b(this.k, c3Var.k);
    }

    public final int hashCode() {
        int iD = y02.d(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iD2 = ij6.d(this.g, ij6.d(this.f, y02.d((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.e), 31), 31);
        String str2 = this.f2520h;
        int iHashCode = (iD2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f2521i;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.j;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        b3 b3Var = this.k;
        return iHashCode3 + (b3Var != null ? b3Var.hashCode() : 0);
    }

    public final String toString() {
        return "DeviceNode(make=" + this.a + ", model=" + this.b + ", osv=" + this.c + ", carrier=" + this.d + ", os=" + this.e + ", w=" + this.f + ", h=" + this.g + ", ua=" + this.f2520h + ", ifa=" + this.f2521i + ", lmt=" + this.j + ", ext=" + this.k + ')';
    }

    public final void b(String str) {
        this.f2520h = str;
    }

    public c3(String str, String str2, String str3, String str4, String str5, int i2, int i3, String str6, String str7, Integer num, b3 b3Var) {
        ij6.w(str, str2, str3, str5);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = i2;
        this.g = i3;
        this.f2520h = str6;
        this.f2521i = str7;
        this.j = num;
        this.k = b3Var;
    }

    public /* synthetic */ c3(String str, String str2, String str3, String str4, String str5, int i2, int i3, String str6) {
        this(str, str2, str3, str4, str5, i2, i3, str6, null, null, null);
    }

    public static c3 a(c3 c3Var) {
        String str = c3Var.a;
        String str2 = c3Var.b;
        String str3 = c3Var.c;
        String str4 = c3Var.d;
        String str5 = c3Var.e;
        int i2 = c3Var.f;
        int i3 = c3Var.g;
        String str6 = c3Var.f2520h;
        String str7 = c3Var.f2521i;
        Integer num = c3Var.j;
        b3 b3Var = c3Var.k;
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        return new c3(str, str2, str3, str4, str5, i2, i3, str6, str7, num, b3Var);
    }

    public final void a(int i2) {
        this.g = i2;
    }

    public final void a(String str) {
        this.f2521i = str;
    }

    public final void a(Integer num) {
        this.j = num;
    }

    public final void a(b3 b3Var) {
        this.k = b3Var;
    }
}
