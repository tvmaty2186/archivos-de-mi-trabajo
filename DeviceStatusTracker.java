package io.adjoe.sdk.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import io.adjoe.core.net.cf;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.l1;
import io.adjoe.core.net.m1;
import io.adjoe.core.net.z3;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class DeviceStatusTracker extends BroadcastReceiver {
    static {
        LogTag logTag = f7.a;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        byte b;
        if (intent != null) {
            try {
                if (intent.getAction() != null) {
                    String action = intent.getAction();
                    int iHashCode = action.hashCode();
                    if (iHashCode != 257757490) {
                        if (iHashCode != 798292259) {
                            if (iHashCode == 823795052 && action.equals("android.intent.action.USER_PRESENT")) {
                                b = 2;
                            } else {
                                b = -1;
                            }
                        } else if (action.equals("android.intent.action.BOOT_COMPLETED")) {
                            b = 1;
                        } else {
                            b = -1;
                        }
                    } else if (action.equals("android.intent.action.DREAMING_STOPPED")) {
                        b = 0;
                    } else {
                        b = -1;
                    }
                    if (b == 0) {
                        ((cf) z3.Z.getValue()).a("o", Boolean.FALSE);
                        LogTag logTag = m1.a;
                        l1.a(context);
                    } else if (b == 1 || b == 2) {
                        LogTag logTag2 = m1.a;
                        l1.a(context);
                    }
                }
            } catch (Exception e) {
                JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Pokemon");
                logWarn.withError(e);
                logWarn.log();
            }
        }
    }
}
