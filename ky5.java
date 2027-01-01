package defpackage;

import com.facebook.react.devsupport.LogBoxModule;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ky5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ LogBoxModule b;

    public /* synthetic */ ky5(LogBoxModule logBoxModule, int i2) {
        this.a = i2;
        this.b = logBoxModule;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        LogBoxModule logBoxModule = this.b;
        switch (i2) {
            case 0:
                LogBoxModule.hide$lambda$1(logBoxModule);
                break;
            case 1:
                LogBoxModule.invalidate$lambda$2(logBoxModule);
                break;
            default:
                LogBoxModule.show$lambda$0(logBoxModule);
                break;
        }
    }
}
