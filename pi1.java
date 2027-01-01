package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class pi1 extends ri1 {
    public static ri1 h(int i2) {
        if (i2 < 0) {
            return ri1.b;
        }
        return i2 > 0 ? ri1.c : ri1.a;
    }

    @Override // defpackage.ri1
    public final ri1 a(int i2, int i3) {
        return h(Integer.compare(i2, i3));
    }

    @Override // defpackage.ri1
    public final ri1 b(long j, long j2) {
        return h(Long.compare(j, j2));
    }

    @Override // defpackage.ri1
    public final ri1 c(Comparable comparable, Comparable comparable2) {
        return h(comparable.compareTo(comparable2));
    }

    @Override // defpackage.ri1
    public final ri1 d(Object obj, Object obj2, Comparator comparator) {
        return h(comparator.compare(obj, obj2));
    }

    @Override // defpackage.ri1
    public final ri1 e(boolean z, boolean z2) {
        return h(Boolean.compare(z, z2));
    }

    @Override // defpackage.ri1
    public final ri1 f(boolean z, boolean z2) {
        return h(Boolean.compare(z2, z));
    }

    @Override // defpackage.ri1
    public final int g() {
        return 0;
    }
}
