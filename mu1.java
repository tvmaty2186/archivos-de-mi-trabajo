package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class mu1 {
    public static u70 a() {
        return new u70();
    }

    public abstract long b();

    public abstract String c();

    public abstract long d();

    public final byte[] e() {
        String str = ((v70) this).d;
        if (str != null) {
            return str.getBytes(dv1.a);
        }
        return null;
    }
}
