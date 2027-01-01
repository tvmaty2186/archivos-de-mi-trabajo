package com.cms.ad.sdk.auto;

import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.lifecycle.AppLifecycleMonitor;
import com.cms.ad.sdk.lifecycle.AppStateListener;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import defpackage.ki1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cms/ad/sdk/auto/AutoTaskManager;", "", "<init>", "()V", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AutoTaskManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0010\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\u0005J\u0010\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bJ\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\u0005¨\u0006\r"}, d2 = {"Lcom/cms/ad/sdk/auto/AutoTaskManager$Companion;", "", "<init>", "()V", "initAutoTask", "", "startAutoCheckCache", "runNow", "", "stopAutonCheckCache", "startAutoRequestConfig", "stopAutonRequestConfig", "startAutoUploadPoint", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void startAutoCheckCache$default(Companion companion, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = false;
            }
            companion.startAutoCheckCache(z);
        }

        public static /* synthetic */ void startAutoRequestConfig$default(Companion companion, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = false;
            }
            companion.startAutoRequestConfig(z);
        }

        public final void initAutoTask() {
            AppLifecycleMonitor.INSTANCE.getInstance().addListener(new AppStateListener() { // from class: com.cms.ad.sdk.auto.AutoTaskManager$Companion$initAutoTask$1
                @Override // com.cms.ad.sdk.lifecycle.AppStateListener
                public void onAppBackground() {
                    if (AdSdkCore.INSTANCE.getStrategy() != null) {
                        AutoTaskManager.Companion companion = AutoTaskManager.INSTANCE;
                        companion.stopAutonRequestConfig();
                        companion.stopAutonCheckCache();
                    }
                }

                @Override // com.cms.ad.sdk.lifecycle.AppStateListener
                public void onAppForeground() {
                    AdSdkCore adSdkCore = AdSdkCore.INSTANCE;
                    if (adSdkCore.getStrategy() != null) {
                        AutoTaskManager.Companion companion = AutoTaskManager.INSTANCE;
                        companion.startAutoRequestConfig(true);
                        AdServiceConfig adServiceConfig = adSdkCore.getAdServiceConfig();
                        if (adServiceConfig == null || !adServiceConfig.getPreloadSwitch()) {
                            companion.startAutoCheckCache(true);
                        }
                    }
                }
            });
        }

        public final void startAutoCheckCache(boolean runNow) {
            AdServiceConfig adServiceConfig = AdSdkCore.INSTANCE.getAdServiceConfig();
            if (adServiceConfig == null || !adServiceConfig.getPreloadSwitch()) {
                ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AutoTaskManager$Companion$startAutoCheckCache$1(runNow, null), 3);
            }
        }

        public final void startAutoRequestConfig(boolean runNow) {
            ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AutoTaskManager$Companion$startAutoRequestConfig$1(runNow, null), 3);
        }

        public final void startAutoUploadPoint() {
            ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AutoTaskManager$Companion$startAutoUploadPoint$1(null), 3);
        }

        public final void stopAutonCheckCache() {
            ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AutoTaskManager$Companion$stopAutonCheckCache$1(null), 3);
        }

        public final void stopAutonRequestConfig() {
            ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AutoTaskManager$Companion$stopAutonRequestConfig$1(null), 3);
        }

        private Companion() {
        }
    }
}
