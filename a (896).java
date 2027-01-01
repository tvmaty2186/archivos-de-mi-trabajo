package com.fingerprintjs.android.fingerprint.info_providers;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import defpackage.gf8;
import java.lang.reflect.InvocationTargetException;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final Context a;

    public a(Context context) {
        context.getClass();
        this.a = context;
    }

    public final String a() {
        Object objR = gf8.R(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.BatteryInfoProviderImpl$batteryHealth$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                Intent intentRegisterReceiver = this.this$0.a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                intentRegisterReceiver.getClass();
                int intExtra = intentRegisterReceiver.getIntExtra("health", -1);
                if (intExtra == -1) {
                    return "";
                }
                this.this$0.getClass();
                switch (intExtra) {
                    case 2:
                        return "good";
                    case 3:
                        return "overheat";
                    case 4:
                        return "dead";
                    case 5:
                        return "over voltage";
                    case 6:
                        return "unspecified failure";
                    case 7:
                        return "cold";
                    default:
                        return "unknown";
                }
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = "";
        }
        return (String) objR;
    }

    public final String b() {
        Object objR = gf8.R(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.BatteryInfoProviderImpl$batteryTotalCapacity$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() throws IllegalAccessException, InstantiationException, InvocationTargetException {
                Object objInvoke = Class.forName("com.android.internal.os.PowerProfile").getMethod("getBatteryCapacity", null).invoke(Class.forName("com.android.internal.os.PowerProfile").getConstructor(Context.class).newInstance(this.this$0.a), null);
                objInvoke.getClass();
                return String.valueOf(((Double) objInvoke).doubleValue());
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = "";
        }
        return (String) objR;
    }
}
