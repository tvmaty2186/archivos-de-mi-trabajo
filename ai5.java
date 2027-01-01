package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.os.PowerManager;
import androidx.core.app.JobIntentService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ai5 {
    public final Context a;
    public final PowerManager.WakeLock b;
    public final PowerManager.WakeLock c;
    public boolean d;

    public ai5(JobIntentService jobIntentService, ComponentName componentName) {
        this.a = jobIntentService.getApplicationContext();
        PowerManager powerManager = (PowerManager) jobIntentService.getSystemService("power");
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
        this.b = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
        PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
        this.c = wakeLockNewWakeLock2;
        wakeLockNewWakeLock2.setReferenceCounted(false);
    }

    public final void a() {
        synchronized (this) {
            try {
                if (this.d) {
                    this.d = false;
                    this.c.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
