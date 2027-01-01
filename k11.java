package defpackage;

import com.facebook.react.bridge.CatalystInstanceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class k11 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ CatalystInstanceImpl b;

    public /* synthetic */ k11(CatalystInstanceImpl catalystInstanceImpl, int i2) {
        this.a = i2;
        this.b = catalystInstanceImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        CatalystInstanceImpl catalystInstanceImpl = this.b;
        switch (i2) {
            case 0:
                catalystInstanceImpl.lambda$destroy$2();
                break;
            case 1:
                catalystInstanceImpl.lambda$destroy$1();
                break;
            case 2:
                catalystInstanceImpl.lambda$onNativeException$6();
                break;
            case 3:
                catalystInstanceImpl.lambda$destroy$0();
                break;
            case 4:
                catalystInstanceImpl.lambda$incrementPendingJSCalls$4();
                break;
            case 5:
                catalystInstanceImpl.lambda$initialize$3();
                break;
            default:
                catalystInstanceImpl.lambda$decrementPendingJSCalls$5();
                break;
        }
    }
}
