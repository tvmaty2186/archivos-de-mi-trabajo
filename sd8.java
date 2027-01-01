package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class sd8 implements kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ e29 b;

    public /* synthetic */ sd8(e29 e29Var, int i2) {
        this.a = i2;
        this.b = e29Var;
    }

    @Override // defpackage.kq5
    public final Object get() {
        int i2 = this.a;
        e29 e29Var = this.b;
        switch (i2) {
            case 0:
                return "New session, milestone updated:\n" + e29Var;
            default:
                return "Pause session, milestone updated:\n" + e29Var;
        }
    }
}
