package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class s07 extends HandlerThread {
    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        AtomicBoolean atomicBoolean = t07.a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            zg0.p("Required value was null.");
        } else {
            t07.f4160h = new Handler(looperMyLooper);
            t07.g();
        }
    }
}
