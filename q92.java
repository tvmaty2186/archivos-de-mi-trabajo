package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class q92 implements k2a {
    public final /* synthetic */ int a;
    public final /* synthetic */ Class b;

    public /* synthetic */ q92(int i2, Class cls) {
        this.a = i2;
        this.b = cls;
    }

    @Override // defpackage.k2a
    public final Object get() {
        int i2 = this.a;
        Class cls = this.b;
        switch (i2) {
            case 0:
                try {
                    return (ve6) cls.getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    gha.q(e);
                    return null;
                }
            default:
                try {
                    return (we6) cls.getConstructor(null).newInstance(null);
                } catch (Exception e2) {
                    gha.q(e2);
                    return null;
                }
        }
    }
}
