package defpackage;

import android.os.Process;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class b6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ b6(Runnable runnable, int i2) {
        this.a = i2;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Runnable runnable = this.b;
        switch (i2) {
            case 0:
                Process.setThreadPriority(10);
                runnable.run();
                break;
            default:
                try {
                    runnable.run();
                } catch (RuntimeException e) {
                    Log.e("ServiceConnMgrImpl", "error caused by ", e);
                    return;
                }
                break;
        }
    }
}
