package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ht7 {
    public final String a;
    public final int b;
    public final String c;
    public final boolean d;
    public final float e;
    public final boolean f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2957h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2958i;

    public ht7(String str, int i2, String str2, boolean z, float f, boolean z2, long j, boolean z3, boolean z4) {
        str2.getClass();
        this.a = str;
        this.b = i2;
        this.c = str2;
        this.d = z;
        this.e = f;
        this.f = z2;
        this.g = j;
        this.f2957h = z3;
        this.f2958i = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ht7)) {
            return false;
        }
        ht7 ht7Var = (ht7) obj;
        return this.a.equals(ht7Var.a) && this.b == ht7Var.b && Intrinsics.b(this.c, ht7Var.c) && this.d == ht7Var.d && Float.compare(this.e, ht7Var.e) == 0 && this.f == ht7Var.f && this.g == ht7Var.g && this.f2957h == ht7Var.f2957h && this.f2958i == ht7Var.f2958i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2958i) + qub.a(y02.c(qub.a(js1.a(this.e, qub.a(y02.d(ij6.d(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d), 31), 31, this.f), 31, this.g), 31, this.f2957h);
    }

    public final String toString() {
        StringBuilder sbL = v10.l(this.b, "PlayStatisticsUiState(taskId=", this.a, ", taskIndex=", ", userId=");
        dv9.y(sbL, this.c, ", eligible=", this.d, ", progress=");
        sbL.append(this.e);
        sbL.append(", completed=");
        sbL.append(this.f);
        sbL.append(", lapSequence=");
        sbL.append(this.g);
        sbL.append(", isDoubleReward=");
        sbL.append(this.f2957h);
        sbL.append(", finished=");
        sbL.append(this.f2958i);
        sbL.append(")");
        return sbL.toString();
    }
}
