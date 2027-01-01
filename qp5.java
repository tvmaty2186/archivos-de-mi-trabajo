package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class qp5 implements kq5 {
    public final kq5 a;
    public volatile Object b;

    public qp5(kq5 kq5Var) {
        this.a = kq5Var;
    }

    @Override // defpackage.kq5
    public final Object get() {
        Object obj = this.b;
        if (obj != null) {
            return obj;
        }
        Object obj2 = this.a.get();
        this.b = obj2;
        return obj2;
    }
}
