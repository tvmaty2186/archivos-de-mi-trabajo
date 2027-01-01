package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface ym6 {
    @qx2
    default long now() {
        return nowNanos() / 1000000;
    }

    @qx2
    long nowNanos();
}
