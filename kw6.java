package defpackage;

import com.newleaf.app.android.victor.cmsrn.bridge.loading.NativeLoadingModule;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class kw6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ NativeLoadingModule b;

    public /* synthetic */ kw6(NativeLoadingModule nativeLoadingModule, int i2) {
        this.a = i2;
        this.b = nativeLoadingModule;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        NativeLoadingModule nativeLoadingModule = this.b;
        switch (i2) {
            case 0:
                NativeLoadingModule.invalidate$lambda$0(nativeLoadingModule);
                break;
            case 1:
                NativeLoadingModule.showLoading$lambda$0(nativeLoadingModule);
                break;
            default:
                NativeLoadingModule.hideLoading$lambda$0(nativeLoadingModule);
                break;
        }
    }
}
