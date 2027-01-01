package com.moloco.sdk.internal.services.bidtoken;

import android.os.Build;
import defpackage.ij6;
import defpackage.y02;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public f(String str, String str2, String str3, String str4) {
        String str5 = Build.VERSION.RELEASE;
        str.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (!Intrinsics.b(this.a, fVar.a)) {
            return false;
        }
        String str = Build.VERSION.RELEASE;
        return Intrinsics.b(str, str) && this.b.equals(fVar.b) && this.c.equals(fVar.c) && this.d.equals(fVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + y02.d(y02.d(y02.d(this.a.hashCode() * 31, 31, Build.VERSION.RELEASE), 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BidTokenDeviceRequestInfo(language=");
        sb.append(this.a);
        sb.append(", osVersion=");
        sb.append(Build.VERSION.RELEASE);
        sb.append(", make=");
        sb.append(this.b);
        sb.append(", model=");
        sb.append(this.c);
        sb.append(", hardwareVersion=");
        return ij6.i(')', this.d, sb);
    }
}
