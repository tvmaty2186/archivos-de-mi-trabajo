package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uc2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ vc2 b;

    public /* synthetic */ uc2(vc2 vc2Var, int i2) {
        this.a = i2;
        this.b = vc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        vc2 vc2Var = this.b;
        switch (i2) {
            case 0:
                vc2.a(vc2Var);
                break;
            default:
                vc2.b(vc2Var);
                break;
        }
    }
}
