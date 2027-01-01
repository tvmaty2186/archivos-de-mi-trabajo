package com.bytedance.sdk.openadsdk;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.fby.ycx.lt;
import com.bytedance.sdk.openadsdk.oty.sya;
import com.bytedance.sdk.openadsdk.pmi.zb;
import com.bytedance.sdk.openadsdk.pmi.zb.ycx;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class BusMonitorDependWrapper implements zb {
    private zb ycx;
    private lt zb;

    public BusMonitorDependWrapper(zb zbVar) {
        this.ycx = zbVar;
    }

    public static Context getReflectContext() {
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, null);
            return (Application) objInvoke.getClass().getMethod("getApplication", null).invoke(objInvoke, null);
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07c", "efs+uAyyYNOPWPNYnBSuLGz8LIUTuXs=", "XOs5pwa6ZcKDXvRSggWlME8=", 101);
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.pmi.zb
    public Context getContext() {
        zb zbVar = this.ycx;
        return (zbVar == null || zbVar.getContext() == null) ? getReflectContext() : this.ycx.getContext();
    }

    @Override // com.bytedance.sdk.openadsdk.pmi.zb
    public lt getHandler() {
        zb zbVar = this.ycx;
        if (zbVar != null && zbVar.getHandler() != null) {
            return this.ycx.getHandler();
        }
        if (this.zb == null) {
            this.zb = new lt(new Handler(getSafeHandlerThread("pag_monitor", 0).getLooper())) { // from class: com.bytedance.sdk.openadsdk.BusMonitorDependWrapper.1
                @Override // com.bytedance.sdk.component.fby.ycx.lt
                public boolean ycx() {
                    return false;
                }
            };
        }
        return this.zb;
    }

    @Override // com.bytedance.sdk.openadsdk.pmi.zb
    public int getOnceLogCount() {
        zb zbVar = this.ycx;
        if (zbVar != null) {
            return zbVar.getOnceLogCount();
        }
        return 20;
    }

    @Override // com.bytedance.sdk.openadsdk.pmi.zb
    public int getOnceLogInterval() {
        zb zbVar = this.ycx;
        if (zbVar != null) {
            return zbVar.getOnceLogInterval();
        }
        return 1000;
    }

    @Override // com.bytedance.sdk.openadsdk.pmi.zb
    public HandlerThread getSafeHandlerThread(String str, int i2) {
        HandlerThread safeHandlerThread;
        zb zbVar = this.ycx;
        if (zbVar != null && (safeHandlerThread = zbVar.getSafeHandlerThread(str, i2)) != null) {
            return safeHandlerThread;
        }
        HandlerThread handlerThread = new HandlerThread("pag_monitor");
        handlerThread.start();
        return handlerThread;
    }

    @Override // com.bytedance.sdk.openadsdk.pmi.zb
    public int getUploadIntervalTime() {
        int uploadIntervalTime;
        zb zbVar = this.ycx;
        if (zbVar == null || (uploadIntervalTime = zbVar.getUploadIntervalTime()) < 3600000) {
            return 86400000;
        }
        return uploadIntervalTime;
    }

    @Override // com.bytedance.sdk.openadsdk.pmi.zb
    public boolean isMonitorOpen() {
        zb zbVar = this.ycx;
        if (zbVar != null) {
            return zbVar.isMonitorOpen();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.pmi.zb
    public void onMonitorUpload(List<ycx> list) {
        zb zbVar = this.ycx;
        if (zbVar != null) {
            zbVar.onMonitorUpload(list);
        }
    }
}
