package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class v3c implements u6c {
    public final /* synthetic */ int a;
    public final /* synthetic */ ws1 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Integer d;

    public /* synthetic */ v3c(Object obj, ws1 ws1Var, Integer num, int i2) {
        this.a = i2;
        this.c = obj;
        this.d = num;
        this.b = ws1Var;
    }

    @Override // defpackage.h49
    public final void p() {
        int i2 = this.a;
        Integer num = this.d;
        Object obj = this.c;
        switch (i2) {
            case 0:
                ((j7c) obj).d(num);
                break;
            default:
                ((j7c) obj).a(num);
                break;
        }
    }
}
