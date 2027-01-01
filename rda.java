package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rda {
    public static final void a(rda rdaVar, long j, int i2) {
        rdaVar.getClass();
        if (i2 < 0 || i2 >= 1000000000) {
            gha.i(dv9.h("Timestamp nanoseconds out of range: ", i2));
        } else if (-62135596800L > j || j >= 253402300800L) {
            gha.i(y02.i(j, "Timestamp seconds out of range: "));
        }
    }
}
