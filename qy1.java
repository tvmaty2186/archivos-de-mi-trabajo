package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class qy1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Bundle b;
    public final /* synthetic */ uy1 c;

    public /* synthetic */ qy1(uy1 uy1Var, Bundle bundle, int i2) {
        this.a = i2;
        this.c = uy1Var;
        this.b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Bundle bundle = this.b;
        uy1 uy1Var = this.c;
        switch (i2) {
            case 0:
                uy1Var.b.onUnminimized(bundle);
                break;
            case 1:
                uy1Var.b.onMessageChannelReady(bundle);
                break;
            case 2:
                uy1Var.b.onWarmupCompleted(bundle);
                break;
            default:
                uy1Var.b.onMinimized(bundle);
                break;
        }
    }
}
