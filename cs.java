package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class cs implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ gs b;

    public /* synthetic */ cs(gs gsVar, int i2) {
        this.a = i2;
        this.b = gsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        gs gsVar = this.b;
        switch (i2) {
            case 0:
                try {
                    gsVar.h();
                    return;
                } finally {
                    gsVar.f();
                }
            default:
                gsVar.f();
                return;
        }
    }
}
