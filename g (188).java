package com.fingerprintjs.android.fingerprint.info_providers;

import android.hardware.fingerprint.FingerprintManager;
import defpackage.gf8;
import defpackage.sn3;
import defpackage.un3;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class g {
    public final un3 a;

    public g(un3 un3Var) {
        this.a = un3Var;
    }

    public final FingerprintSensorStatus a() {
        Object objR = gf8.R(1000L, new Function0<FingerprintSensorStatus>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.FingerprintSensorInfoProviderImpl$getStatus$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FingerprintSensorStatus invoke() {
                un3 un3Var = this.this$0.a;
                un3Var.getClass();
                FingerprintManager fingerprintManagerC = sn3.c(un3Var.a);
                if (fingerprintManagerC == null || !sn3.e(fingerprintManagerC)) {
                    return FingerprintSensorStatus.NOT_SUPPORTED;
                }
                FingerprintManager fingerprintManagerC2 = sn3.c(this.this$0.a.a);
                return (fingerprintManagerC2 == null || !sn3.d(fingerprintManagerC2)) ? FingerprintSensorStatus.SUPPORTED : FingerprintSensorStatus.ENABLED;
            }
        });
        FingerprintSensorStatus fingerprintSensorStatus = FingerprintSensorStatus.UNKNOWN;
        if (Result.m812isFailureimpl(objR)) {
            objR = fingerprintSensorStatus;
        }
        return (FingerprintSensorStatus) objR;
    }
}
