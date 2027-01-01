package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class bz extends s1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ dz b;

    public bz(dz dzVar, int i2) {
        this.a = i2;
        this.b = dzVar;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b.a.keySet().asList().get(this.a);
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.b.c(this.a);
    }

    @Override // defpackage.s1, java.util.Map.Entry
    public final Object setValue(Object obj) {
        return this.b.d(this.a, obj);
    }
}
