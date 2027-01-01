package com.moloco.sdk.internal.services;

import android.os.Build;
import defpackage.ij6;
import defpackage.js1;
import defpackage.y02;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a0 {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final int e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f1685h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f1686i;
    public final String j;
    public final String k;

    public a0(String str, String str2, String str3, boolean z, int i2, String str4, String str5, float f, long j, String str6, String str7) {
        Build.VERSION.RELEASE.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = i2;
        this.f = str4;
        this.g = str5;
        this.f1685h = f;
        this.f1686i = j;
        this.j = str6;
        this.k = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        if (!this.a.equals(a0Var.a) || !this.b.equals(a0Var.b) || !this.c.equals(a0Var.c) || this.d != a0Var.d) {
            return false;
        }
        String str = Build.VERSION.RELEASE;
        return Intrinsics.b(str, str) && this.e == a0Var.e && Intrinsics.b(this.f, a0Var.f) && this.g.equals(a0Var.g) && Float.compare(this.f1685h, a0Var.f1685h) == 0 && this.f1686i == a0Var.f1686i && this.j.equals(a0Var.j) && this.k.equals(a0Var.k);
    }

    public final int hashCode() {
        return this.k.hashCode() + y02.d(y02.c(js1.a(this.f1685h, y02.d(y02.d(ij6.d(this.e, y02.d((((Boolean.hashCode(this.d) + y02.d(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31) - 861391249) * 31, 31, Build.VERSION.RELEASE), 31), 31, this.f), 31, this.g), 31), 31, this.f1686i), 31, this.j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceInfo(manufacturer=");
        sb.append(this.a);
        sb.append(", model=");
        sb.append(this.b);
        sb.append(", hwVersion=");
        sb.append(this.c);
        sb.append(", isTablet=");
        sb.append(this.d);
        sb.append(", os=android, osVersion=");
        sb.append(Build.VERSION.RELEASE);
        sb.append(", apiLevel=");
        sb.append(this.e);
        sb.append(", language=");
        sb.append(this.f);
        sb.append(", mobileCarrier=");
        sb.append(this.g);
        sb.append(", screenDensity=");
        sb.append(this.f1685h);
        sb.append(", dbtMs=");
        sb.append(this.f1686i);
        sb.append(", hardware=");
        sb.append(this.j);
        sb.append(", brand=");
        return ij6.i(')', this.k, sb);
    }
}
