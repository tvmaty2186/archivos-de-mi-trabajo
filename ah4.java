package defpackage;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class ah4 extends dh0 {
    public final Handler a;

    public ah4(Looper looper) {
        looper.getClass();
        this.a = new Handler(looper);
    }

    @Override // defpackage.dh0
    public final void d(Runnable runnable) {
        runnable.getClass();
        this.a.removeCallbacks(runnable);
    }

    @Override // defpackage.dh0
    public final void e(Runnable runnable, long j) {
        runnable.getClass();
        Handler handler = this.a;
        if (j > 0) {
            handler.postDelayed(runnable, j);
        } else if (Intrinsics.b(Looper.myLooper(), handler.getLooper())) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    public ah4(Handler handler) {
        this.a = handler;
    }
}
