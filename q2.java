package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class q2 {
    public static final q2 c;
    public static final q2 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (w2.d) {
            d = null;
            c = null;
        } else {
            d = new q2(false, null);
            c = new q2(true, null);
        }
    }

    public q2(boolean z, Throwable th) {
        this.a = z;
        this.b = th;
    }
}
