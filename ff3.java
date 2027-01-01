package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ff3 implements kv5, jv5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ float b;

    public /* synthetic */ ff3(float f, int i2) {
        this.a = i2;
        this.b = f;
    }

    @Override // defpackage.kv5
    public final void invoke(Object obj) {
        int i2 = this.a;
        float f = this.b;
        switch (i2) {
            case 0:
                ((pu7) obj).l(f);
                break;
            default:
                ((ou7) obj).l(f);
                break;
        }
    }
}
