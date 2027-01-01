package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b3a implements n29 {
    public final s2a a;
    public final String b;
    public boolean c;

    public b3a(s2a s2aVar, String str) {
        this.a = s2aVar;
        this.b = str;
    }

    public final void d() {
        if (this.c) {
            l8c.x(21, "statement is closed");
            throw null;
        }
    }

    @Override // defpackage.n29
    public void reset() {
        d();
    }
}
