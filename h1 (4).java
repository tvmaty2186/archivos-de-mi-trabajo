package io.adjoe.core.net;

import android.graphics.Point;
import defpackage.v10;
import defpackage.y02;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h1 {
    public final Point a;
    public final long b;
    public final String c;
    public final String d;
    public final int e;

    public h1(Point point, long j, String str, String str2, int i2) {
        point.getClass();
        str.getClass();
        str2.getClass();
        this.a = point;
        this.b = j;
        this.c = str;
        this.d = str2;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return Intrinsics.b(this.a, h1Var.a) && this.b == h1Var.b && Intrinsics.b(this.c, h1Var.c) && Intrinsics.b(this.d, h1Var.d) && this.e == h1Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + y02.d(y02.d(y02.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackendSetupInfo(screenSize=");
        sb.append(this.a);
        sb.append(", appVersion=");
        sb.append(this.b);
        sb.append(", appId=");
        sb.append(this.c);
        sb.append(", deviceType=");
        sb.append(this.d);
        sb.append(", targetSDKVersion=");
        return v10.g(sb, this.e, ')');
    }
}
