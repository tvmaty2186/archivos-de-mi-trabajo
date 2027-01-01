package com.applovin.impl.adview;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ f b;

    public /* synthetic */ t(f fVar, int i2) {
        this.a = i2;
        this.b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                fVar.e();
                break;
            default:
                fVar.f();
                break;
        }
    }
}
