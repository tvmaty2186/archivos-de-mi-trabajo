package defpackage;

import com.tapjoy.TapjoyConnectCore;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class o7a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ TapjoyConnectCore b;

    public /* synthetic */ o7a(TapjoyConnectCore tapjoyConnectCore, int i2) {
        this.a = i2;
        this.b = tapjoyConnectCore;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        TapjoyConnectCore tapjoyConnectCore = this.b;
        switch (i2) {
            case 0:
                tapjoyConnectCore.d();
                break;
            case 1:
                tapjoyConnectCore.c();
                break;
            default:
                tapjoyConnectCore.b();
                break;
        }
    }
}
