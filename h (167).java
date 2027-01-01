package com.fingerprintjs.android.fingerprint.info_providers;

import android.app.ActivityManager;
import android.content.pm.ConfigurationInfo;
import defpackage.gf8;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class h {
    public final ActivityManager a;

    public h(ActivityManager activityManager) {
        this.a = activityManager;
    }

    public final String a() {
        Object objR = gf8.R(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.GpuInfoProviderImpl$glesVersion$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                ActivityManager activityManager = this.this$0.a;
                activityManager.getClass();
                ConfigurationInfo deviceConfigurationInfo = activityManager.getDeviceConfigurationInfo();
                deviceConfigurationInfo.getClass();
                String glEsVersion = deviceConfigurationInfo.getGlEsVersion();
                glEsVersion.getClass();
                return glEsVersion;
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = "";
        }
        return (String) objR;
    }
}
