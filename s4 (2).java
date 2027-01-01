package io.adjoe.core.net;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.internal.DeviceStatusService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s4 implements ServiceConnection {
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Adjoe Service Connected");
        logTrace.withTag(DeviceStatusService.c);
        logTrace.log();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Adjoe Service Disconnected");
        logWarn.withTag(DeviceStatusService.c);
        logWarn.log();
    }
}
