package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Integer f;
    public final k0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i0 f1723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m0 f1724i;

    public h0(String str, String str2, String str3, String str4, String str5, Integer num, k0 k0Var, i0 i0Var, m0 m0Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = num;
        this.g = k0Var;
        this.f1723h = i0Var;
        this.f1724i = m0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Intrinsics.b(this.a, h0Var.a) && Intrinsics.b(this.b, h0Var.b) && Intrinsics.b(this.c, h0Var.c) && Intrinsics.b(this.d, h0Var.d) && Intrinsics.b(this.e, h0Var.e) && Intrinsics.b(this.f, h0Var.f) && Intrinsics.b(this.g, h0Var.g) && Intrinsics.b(this.f1723h, h0Var.f1723h) && Intrinsics.b(this.f1724i, h0Var.f1724i);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        k0 k0Var = this.g;
        int iHashCode7 = (iHashCode6 + (k0Var == null ? 0 : k0Var.hashCode())) * 31;
        i0 i0Var = this.f1723h;
        int iHashCode8 = (iHashCode7 + (i0Var == null ? 0 : i0Var.hashCode())) * 31;
        m0 m0Var = this.f1724i;
        return iHashCode8 + (m0Var != null ? m0Var.hashCode() : 0);
    }

    public final String toString() {
        return "DEC(appName=" + this.a + ", ctaUrl=" + this.b + ", ctaTrackingUrl=" + this.c + ", impressionTrackingUrl=" + this.d + ", skipToDECTrackingUrl=" + this.e + ", appNameFontSize=" + this.f + ", decCta=" + this.g + ", decAppIcon=" + this.f1723h + ", decRating=" + this.f1724i + ')';
    }
}
