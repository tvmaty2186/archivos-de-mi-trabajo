package com.fingerprintjs.android.fingerprint.info_providers;

import android.os.Build;
import defpackage.gf8;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class k {
    public final String a() {
        Object objR = gf8.R(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.OsBuildInfoProviderImpl$androidVersion$1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                String str = Build.VERSION.RELEASE;
                str.getClass();
                return str;
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = "";
        }
        return (String) objR;
    }

    public final String b() {
        Object objR = gf8.R(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.OsBuildInfoProviderImpl$fingerprint$1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                String str = Build.FINGERPRINT;
                str.getClass();
                return str;
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = "";
        }
        return (String) objR;
    }

    public final String c() {
        Object objR = gf8.R(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.OsBuildInfoProviderImpl$kernelVersion$1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                String property = System.getProperty("os.version");
                property.getClass();
                return property;
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = "";
        }
        return (String) objR;
    }

    public final String d() {
        Object objR = gf8.R(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.OsBuildInfoProviderImpl$manufacturerName$1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                String str = Build.MANUFACTURER;
                str.getClass();
                return str;
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = "";
        }
        return (String) objR;
    }

    public final String e() {
        Object objR = gf8.R(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.OsBuildInfoProviderImpl$modelName$1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                String str = Build.MODEL;
                str.getClass();
                return str;
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = "";
        }
        return (String) objR;
    }

    public final String f() {
        Object objR = gf8.R(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.OsBuildInfoProviderImpl$sdkVersion$1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return String.valueOf(Build.VERSION.SDK_INT);
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = "";
        }
        return (String) objR;
    }
}
