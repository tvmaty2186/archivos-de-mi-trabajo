package io.adjoe.core.net;

import android.app.Application;
import android.os.Build;
import android.os.Process;
import io.adjoe.logger.LogTag;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class bd {
    public static final LogTag a = f7.a;
    public static final AtomicReference b = new AtomicReference("");
    public static final AtomicReference c = new AtomicReference("");

    public static boolean a() {
        String processName;
        if (Build.VERSION.SDK_INT >= 28) {
            processName = Application.getProcessName();
        } else {
            try {
                processName = (String) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", null).invoke(null, null);
            } catch (Exception unused) {
                processName = "PID" + Process.myPid();
            }
        }
        if (Cif.a(processName)) {
            return false;
        }
        AtomicReference atomicReference = c;
        return Cif.a((String) atomicReference.get()) ? io.adjoe.sdk.internal.o.a(processName, b.get()) : io.adjoe.sdk.internal.o.a(processName, atomicReference.get());
    }
}
