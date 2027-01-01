package defpackage;

import com.tiktok.appevents.TTAppEventLogger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g6a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ TTAppEventLogger b;

    public /* synthetic */ g6a(TTAppEventLogger tTAppEventLogger, int i2) {
        this.a = i2;
        this.b = tTAppEventLogger;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        TTAppEventLogger tTAppEventLogger = this.b;
        switch (i2) {
            case 0:
                tTAppEventLogger.clearAllImmediately();
                break;
            case 1:
                tTAppEventLogger.lambda$new$0();
                break;
            default:
                tTAppEventLogger.lambda$fetchGlobalConfig$7();
                break;
        }
    }
}
