package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class xy2 implements ly2 {
    public volatile jd7 a;

    @Override // defpackage.ly2
    public final my2 a(String str) {
        if (this.a == null) {
            synchronized (xy2.class) {
                try {
                    if (this.a == null) {
                        this.a = new jd7();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return new yy2(this.a, str, 0);
    }
}
