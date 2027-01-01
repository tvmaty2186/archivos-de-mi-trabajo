package com.tiktok.appevents;

import androidx.annotation.NonNull;
import com.tiktok.iap.TTInAppPurchaseWrapper;
import com.tiktok.util.JSON;
import com.tiktok.util.TTUtil;
import defpackage.ds5;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
class TTActivityLifecycleCallbacksListener extends TTLifeCycleCallbacksAdapter {
    private static boolean isPaused = false;
    private final TTAppEventLogger appEventLogger;
    private long bgStart = 0;
    private long fgStart = System.currentTimeMillis();

    public TTActivityLifecycleCallbacksListener(TTAppEventLogger tTAppEventLogger) {
        this.appEventLogger = tTAppEventLogger;
    }

    public static boolean isBackground() {
        return isPaused;
    }

    private void reportBackground(long j) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            JSONObject metaWithTS = TTUtil.getMetaWithTS(Long.valueOf(j));
            JSON.putLong(metaWithTS, "latency", jCurrentTimeMillis);
            this.appEventLogger.monitorMetric("background", metaWithTS, null);
        } catch (Throwable unused) {
        }
    }

    private void reportForeground(long j) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            JSONObject metaWithTS = TTUtil.getMetaWithTS(Long.valueOf(j));
            JSON.putLong(metaWithTS, "latency", jCurrentTimeMillis);
            this.appEventLogger.monitorMetric("foreground", metaWithTS, null);
        } catch (Throwable unused) {
        }
    }

    @Override // com.tiktok.appevents.TTLifeCycleCallbacksAdapter, defpackage.e92
    public void onDestroy(@NonNull ds5 ds5Var) {
        this.appEventLogger.stopScheduler();
    }

    @Override // com.tiktok.appevents.TTLifeCycleCallbacksAdapter, defpackage.e92
    public void onPause(@NonNull ds5 ds5Var) {
        reportForeground(this.fgStart);
        this.bgStart = System.currentTimeMillis();
        this.appEventLogger.stopScheduler();
        isPaused = true;
        TTInAppPurchaseWrapper.registerIapTrack();
    }

    @Override // com.tiktok.appevents.TTLifeCycleCallbacksAdapter, defpackage.e92
    public void onResume(@NonNull ds5 ds5Var) {
        if (isPaused) {
            reportBackground(this.bgStart);
            this.fgStart = System.currentTimeMillis();
            this.appEventLogger.fetchGlobalConfig(0);
            this.appEventLogger.restartScheduler();
            this.appEventLogger.autoEventsManager.track2DayRetentionEvent();
        }
        isPaused = false;
    }

    @Override // com.tiktok.appevents.TTLifeCycleCallbacksAdapter, defpackage.e92
    public void onStop(@NonNull ds5 ds5Var) {
        this.appEventLogger.persistEvents();
        this.appEventLogger.persistMonitor();
    }
}
