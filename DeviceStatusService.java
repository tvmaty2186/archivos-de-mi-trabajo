package io.adjoe.sdk.internal;

import android.app.Service;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.IBinder;
import defpackage.pq1;
import defpackage.qub;
import io.adjoe.core.net.cf;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.r4;
import io.adjoe.core.net.z3;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class DeviceStatusService extends Service {
    public static final LogTag c = f7.k;
    public DeviceStatusTracker a;
    public r4 b;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.b;
    }

    @Override // android.app.Service
    public final void onCreate() {
        this.b = new r4();
        try {
            IntentFilter intentFilter = new IntentFilter();
            int i2 = Build.VERSION.SDK_INT;
            intentFilter.addAction("android.intent.action.DREAMING_STARTED");
            intentFilter.addAction("android.intent.action.DREAMING_STOPPED");
            if (i2 >= 26) {
                intentFilter.addAction("android.intent.action.USER_PRESENT");
            }
            if (intentFilter.countActions() > 0) {
                this.a = new DeviceStatusTracker();
                pq1.registerReceiver(getApplicationContext(), this.a, intentFilter, 4);
                JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Registered DeviceStatusTracker Intent Receiver");
                logTrace.withTag(c);
                logTrace.log();
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error in DeviceStatusService onCreate"), new LogTag[]{c}, e);
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        try {
            ((cf) z3.Z.getValue()).a("o", Boolean.FALSE);
            DeviceStatusTracker deviceStatusTracker = this.a;
            if (deviceStatusTracker != null) {
                unregisterReceiver(deviceStatusTracker);
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error in DeviceStatusService onDestroy"), new LogTag[]{c}, e);
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        super.onStartCommand(intent, i2, i3);
        return 1;
    }
}
