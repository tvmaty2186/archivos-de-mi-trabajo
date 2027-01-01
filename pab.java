package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class pab extends ThreadLocal {
    public final /* synthetic */ int a;

    public pab(int i2) {
        this.a = i2;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        return new Object[this.a];
    }
}
