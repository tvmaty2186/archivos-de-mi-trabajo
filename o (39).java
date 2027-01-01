package com.moloco.sdk.internal.services.bidtoken.providers;

import defpackage.ij6;
import defpackage.v10;
import defpackage.y02;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o {
    public final String a;
    public final long b;
    public final long c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1693h;

    public o(String str, long j, long j2, int i2, int i3, int i4, int i5, int i6) {
        str.getClass();
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.f1693h = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.b(this.a, oVar.a) && this.b == oVar.b && this.c == oVar.c && this.d == oVar.d && this.e == oVar.e && this.f == oVar.f && this.g == oVar.g && this.f1693h == oVar.f1693h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1693h) + ij6.d(this.g, ij6.d(this.f, ij6.d(this.e, ij6.d(this.d, y02.c(y02.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IlrdSignal(sessionId=");
        sb.append(this.a);
        sb.append(", sessionStartTs=");
        sb.append(this.b);
        sb.append(", lastImpressionTs=");
        sb.append(this.c);
        sb.append(", bannerImpressionCount=");
        sb.append(this.d);
        sb.append(", mrecImpressionCount=");
        sb.append(this.e);
        sb.append(", nativeImpressionCount=");
        sb.append(this.f);
        sb.append(", interstitialImpressionCount=");
        sb.append(this.g);
        sb.append(", rewardedImpressionCount=");
        return v10.g(sb, this.f1693h, ')');
    }
}
