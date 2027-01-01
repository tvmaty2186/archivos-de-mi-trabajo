package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class tx extends l8c {
    public static volatile tx k;
    public static final sx l = new sx(0);
    public final cb2 j = new cb2();

    public static tx z() {
        if (k != null) {
            return k;
        }
        synchronized (tx.class) {
            try {
                if (k == null) {
                    k = new tx();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return k;
    }
}
