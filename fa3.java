package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class fa3 extends yq6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ea3 b;

    public fa3(ea3 ea3Var, int i2) {
        this.a = i2;
        this.b = ea3Var;
    }

    @Override // defpackage.wq6
    public final int getCount() {
        return this.b.e.counts[this.a];
    }

    @Override // defpackage.wq6
    public final Object getElement() {
        return this.b.e.enumConstants[this.a];
    }
}
