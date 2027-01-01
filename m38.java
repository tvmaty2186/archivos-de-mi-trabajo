package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class m38 {
    public final Object[] a;
    public int b;

    public m38(int i2) {
        if (i2 > 0) {
            this.a = new Object[i2];
        } else {
            zg0.p("The max pool size must be > 0");
            throw null;
        }
    }

    public void a(wy wyVar) {
        int i2 = this.b;
        Object[] objArr = this.a;
        if (i2 < objArr.length) {
            objArr[i2] = wyVar;
            this.b = i2 + 1;
        }
    }

    public m38() {
        this.a = new Object[256];
    }
}
