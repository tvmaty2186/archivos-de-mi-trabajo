package defpackage;

import com.newleaf.app.android.victor.cmsrn.bridge.appstate.NativeAppStateModule;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class aw6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ NativeAppStateModule b;

    public /* synthetic */ aw6(NativeAppStateModule nativeAppStateModule, int i2) {
        this.a = i2;
        this.b = nativeAppStateModule;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        NativeAppStateModule nativeAppStateModule = this.b;
        switch (i2) {
            case 0:
                NativeAppStateModule.invalidate$lambda$0(nativeAppStateModule);
                break;
            default:
                NativeAppStateModule._init_$lambda$0(nativeAppStateModule);
                break;
        }
    }
}
