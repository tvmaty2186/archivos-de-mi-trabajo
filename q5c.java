package defpackage;

import com.applovin.impl.sdk.m;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q5c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ m b;

    public /* synthetic */ q5c(m mVar, int i2) {
        this.a = i2;
        this.b = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                mVar.W();
                break;
            case 1:
                mVar.X();
                break;
            default:
                mVar.V();
                break;
        }
    }
}
