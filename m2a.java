package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class m2a implements k2a {
    public static final da2 d = new da2(5);
    public final Object a = new Object();
    public volatile k2a b;
    public Object c;

    public m2a(k2a k2aVar) {
        this.b = k2aVar;
    }

    @Override // defpackage.k2a
    public final Object get() {
        k2a k2aVar = this.b;
        da2 da2Var = d;
        if (k2aVar != da2Var) {
            synchronized (this.a) {
                try {
                    if (this.b != da2Var) {
                        Object obj = this.b.get();
                        this.c = obj;
                        this.b = da2Var;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.c;
    }

    public final String toString() {
        Object objF = this.b;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (objF == d) {
            objF = v10.f(this.c, ">", new StringBuilder("<supplier that returned "));
        }
        return v10.f(objF, ")", sb);
    }
}
