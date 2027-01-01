package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class xza implements Comparable {
    public long a;
    public File b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a;
        long j2 = ((xza) obj).a;
        if (j > j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }
}
