package defpackage;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class bn6 implements zca {

    @NotNull
    public static final bn6 a = new bn6();
    public static final long b = System.nanoTime();

    public static long b() {
        return System.nanoTime() - b;
    }

    @Override // defpackage.zca
    public final oi1 a() {
        return new xca(b());
    }

    public final String toString() {
        return "TimeSource(System.nanoTime())";
    }
}
