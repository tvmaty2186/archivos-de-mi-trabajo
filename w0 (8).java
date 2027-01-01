package com.moloco.sdk.internal.ortb.model;

import defpackage.gc9;
import defpackage.ij6;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class w0 {

    @NotNull
    public static final r.b Companion = new r.b();
    public final Integer a;
    public final String b;
    public final Integer c;
    public final Integer d;
    public final u0 e;
    public final String f;
    public final String g;

    public /* synthetic */ w0(int i2, Integer num, String str, Integer num2, Integer num3, u0 u0Var, String str2, String str3) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = num2;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = num3;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = u0Var;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = str2;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return Intrinsics.b(this.a, w0Var.a) && Intrinsics.b(this.b, w0Var.b) && Intrinsics.b(this.c, w0Var.c) && Intrinsics.b(this.d, w0Var.d) && Intrinsics.b(this.e, w0Var.e) && Intrinsics.b(this.f, w0Var.f) && Intrinsics.b(this.g, w0Var.g);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.d;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        u0 u0Var = this.e;
        int iHashCode5 = (iHashCode4 + (u0Var == null ? 0 : u0Var.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DECCtaSerializable(verticalSpacing=");
        sb.append(this.a);
        sb.append(", ctaText=");
        sb.append(this.b);
        sb.append(", buttonWidth=");
        sb.append(this.c);
        sb.append(", fontSize=");
        sb.append(this.d);
        sb.append(", border=");
        sb.append(this.e);
        sb.append(", foregroundColor=");
        sb.append(this.f);
        sb.append(", backgroundColor=");
        return ij6.i(')', this.g, sb);
    }
}
