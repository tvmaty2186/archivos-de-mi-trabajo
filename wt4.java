package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class wt4 {
    public final int a;
    public final int b;
    public final List c;
    public final Set d;
    public boolean e;
    public boolean f;

    public wt4(int i2, int i3) {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.a = i2;
        this.b = i3;
        this.c = arrayList;
        this.d = linkedHashSet;
        this.e = false;
        this.f = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wt4)) {
            return false;
        }
        wt4 wt4Var = (wt4) obj;
        return this.a == wt4Var.a && this.b == wt4Var.b && Intrinsics.b(this.c, wt4Var.c) && Intrinsics.b(this.d, wt4Var.d) && this.e == wt4Var.e && this.f == wt4Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + qub.a((this.d.hashCode() + dv9.a(ij6.d(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c)) * 31, 31, this.e);
    }

    public final String toString() {
        boolean z = this.e;
        boolean z2 = this.f;
        StringBuilder sbM = jl5.m(this.a, this.b, "ImageRequestBatch(version=", ", expectedCount=", ", targets=");
        sbM.append(this.c);
        sbM.append(", completedIndexes=");
        sbM.append(this.d);
        sbM.append(", hasFailedRequest=");
        sbM.append(z);
        sbM.append(", failedOrCancelled=");
        sbM.append(z2);
        sbM.append(")");
        return sbM.toString();
    }
}
