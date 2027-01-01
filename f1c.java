package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f1c {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final long f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2726h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2727i;

    public f1c(int i2, int i3, int i4, long j, long j2, String str, String str2, int i5, int i6) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.e = i6;
        this.f = j;
        this.g = j2;
        this.f2726h = str;
        this.f2727i = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1c)) {
            return false;
        }
        f1c f1cVar = (f1c) obj;
        return this.a == f1cVar.a && this.b == f1cVar.b && this.c == f1cVar.c && this.d == f1cVar.d && this.e == f1cVar.e && this.f == f1cVar.f && this.g == f1cVar.g && Intrinsics.b(this.f2726h, f1cVar.f2726h) && Intrinsics.b(this.f2727i, f1cVar.f2727i);
    }

    public final int hashCode() {
        int iC = y02.c(y02.c(ij6.d(this.e, ij6.d(this.d, ij6.d(this.c, ij6.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31, this.f), 31, this.g);
        String str = this.f2726h;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f2727i;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NativeCrash(sig=");
        sb.append(this.a);
        sb.append(", sigCode=");
        sb.append(this.b);
        sb.append(", crashPid=");
        sb.append(this.c);
        sb.append(", crashTid=");
        sb.append(this.d);
        sb.append(", crashUid=");
        sb.append(this.e);
        sb.append(", startTime=");
        sb.append(this.f);
        sb.append(", crashTime=");
        sb.append(this.g);
        sb.append(", crashSummary=");
        sb.append(this.f2726h);
        sb.append(", crashTraceFilePath=");
        return ij6.i(')', this.f2727i, sb);
    }
}
