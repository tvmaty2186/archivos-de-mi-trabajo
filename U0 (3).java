package io.adjoe.foundation;

import defpackage.ij6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class U0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public U0(String str, String str2, String str3, String str4) {
        ij6.w(str, str2, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U0)) {
            return false;
        }
        U0 u0 = (U0) obj;
        return Intrinsics.b(this.a, u0.a) && Intrinsics.b(this.b, u0.b) && Intrinsics.b(this.c, u0.c) && Intrinsics.b(this.d, u0.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC3008a0.a(this.c, AbstractC3008a0.a(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Registration(requestJson=");
        sb.append(this.a);
        sb.append(", rewardsConnectId=");
        sb.append(this.b);
        sb.append(", sdkAppName=");
        sb.append(this.c);
        sb.append(", sessionId=");
        return ij6.i(')', this.d, sb);
    }
}
