package io.adjoe.sdk.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.qub;
import io.adjoe.core.net.c9;
import io.adjoe.core.net.d9;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.y;
import io.adjoe.core.net.z3;
import io.adjoe.core.net.z4;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class NotificationBroadcastReceiver extends BroadcastReceiver {
    public static final LogTag a = f7.s;

    public static void a(Context context, Intent intent) {
        if (intent.hasExtra("adjoe_user_event")) {
            String stringExtra = intent.getStringExtra("adjoe_user_event");
            HashMap map = new HashMap();
            if (intent.hasExtra(MBridgeConstans.APP_ID)) {
                map.put(MBridgeConstans.APP_ID, intent.getStringExtra(MBridgeConstans.APP_ID));
            }
            try {
                ((z4) z3.G.getValue()).a(context, new c9(stringExtra, d9.USER, new HashMap(), map, null));
            } catch (Exception e) {
                qub.r(((JoeLogger) e7.a.getValue()).warn("Error while posting user event"), new LogTag[]{a}, e);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (!(defaultUncaughtExceptionHandler instanceof y)) {
                y yVar = new y(defaultUncaughtExceptionHandler);
                Thread.setDefaultUncaughtExceptionHandler(yVar);
                y.b = yVar;
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error in setupReporting"), new LogTag[]{f7.u}, e);
        }
        try {
            if (intent.hasExtra("adjoe_action") && "open_app".equals(intent.getStringExtra("adjoe_action"))) {
                context.startActivity(context.getPackageManager().getLaunchIntentForPackage(intent.getStringExtra(MBridgeConstans.APP_ID)));
            }
            a(context, intent);
        } catch (Exception e2) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error"), new LogTag[]{a}, e2);
        }
    }
}
