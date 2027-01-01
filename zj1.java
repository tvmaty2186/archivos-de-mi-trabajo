package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zj1 implements sk1, jv5, kv5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zj1(int i2, long j, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj2;
    }

    @Override // defpackage.sk1
    public Object c(tr trVar) {
        int i2 = this.a;
        return this.b;
    }

    @Override // defpackage.jv5
    public void invoke(Object obj) {
        switch (this.a) {
            case 2:
                ((ck) obj).getClass();
                break;
            default:
                ((dk) obj).getClass();
                break;
        }
    }

    public /* synthetic */ zj1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
