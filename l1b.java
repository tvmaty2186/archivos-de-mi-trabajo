package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l1b implements Comparable {
    public final int a;
    public final int b;
    public final int c;

    public l1b(int i2, int i3, int i4) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(l1b l1bVar) {
        l1bVar.getClass();
        int iC = Intrinsics.c(this.a, l1bVar.a);
        if (iC != 0) {
            return iC;
        }
        int iC2 = Intrinsics.c(this.b, l1bVar.b);
        return iC2 != 0 ? iC2 : Intrinsics.c(this.c, l1bVar.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1b)) {
            return false;
        }
        l1b l1bVar = (l1b) obj;
        return this.a == l1bVar.a && this.b == l1bVar.b && this.c == l1bVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ij6.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('.');
        sb.append(this.b);
        sb.append('.');
        sb.append(this.c);
        return sb.toString();
    }
}
