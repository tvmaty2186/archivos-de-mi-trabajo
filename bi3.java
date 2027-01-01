package defpackage;

import com.google.common.collect.ImmutableList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public interface bi3 {
    void b(fi3 fi3Var);

    default ImmutableList c() {
        return ImmutableList.of();
    }

    int d(di3 di3Var, sp3 sp3Var);

    boolean e(di3 di3Var);

    void release();

    void seek(long j, long j2);
}
