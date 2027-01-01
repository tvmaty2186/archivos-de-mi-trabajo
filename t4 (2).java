package io.adjoe.core.net;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.qub;
import defpackage.r77;
import defpackage.s09;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.R;
import io.adjoe.sdk.internal.NotificationBroadcastReceiver;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class t4 {
    public static final AtomicBoolean a = new AtomicBoolean();
    public static final LogTag b = f7.s;

    public static void a(Context context) {
        if (context == null || a.getAndSet(true)) {
            return;
        }
        Collection<g7> collectionValues = fe.b.a(context).c().values();
        cf cfVar = (cf) z3.Z.getValue();
        cfVar.getClass();
        if (!cfVar.a.get("config_EnableEngageNotification", false)) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                a(context, ((g7) it.next()).a);
            }
            return;
        }
        for (g7 g7Var : collectionValues) {
            if (g7Var.q) {
                if (g7Var.b == null) {
                    JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Partner App name is null. This is used in user notification.");
                    logWarn.withTag(b);
                    logWarn.withError(new Exception("Partner App name is null"));
                    logWarn.log();
                }
                a(context, g7Var.a);
            } else {
                if (g7Var.e) {
                    long j = 0;
                    for (c0 c0Var : fe.b.a(context).a(g7Var.a)) {
                        j += c0Var.c - c0Var.b;
                    }
                    if (j <= 0) {
                        try {
                            String str = g7Var.a;
                            String str2 = (String) ((cf) z3.Z.getValue()).a("config_Currency", String.class, "rewards");
                            String str3 = g7Var.b;
                            String string = context.getResources().getString(R.string.adjoe_sdk_engagement_notification_title, str2);
                            String string2 = context.getResources().getString(R.string.adjoe_sdk_engagement_notification_text, str3);
                            Bitmap bitmapA = o1.a(context, str);
                            y6.a(context);
                            r77 r77Var = new r77(context, "playtime_default");
                            r77Var.h(string);
                            r77Var.g(string2);
                            r77Var.r(string2);
                            r77Var.P.icon = R.drawable.adjoe_sdk_ic_games;
                            s09 s09Var = new s09(context.getResources(), bitmapA);
                            s09Var.a();
                            r77Var.k(o1.a(s09Var));
                            r77Var.l = 2;
                            r77Var.j(2, true);
                            r77Var.d(true);
                            Intent intent = new Intent(context, (Class<?>) NotificationBroadcastReceiver.class);
                            intent.putExtra("adjoe_action", "open_app");
                            intent.putExtra(MBridgeConstans.APP_ID, str);
                            intent.putExtra("adjoe_user_event", "app_engage_clicked");
                            int iHashCode = str.hashCode();
                            r77Var.g = PendingIntent.getBroadcast(context, iHashCode, intent, a());
                            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                            if (notificationManager != null) {
                                notificationManager.notify(str, iHashCode + 4367, r77Var.b());
                            }
                            HashMap map = new HashMap();
                            map.put("AppID", str);
                            c9 c9Var = new c9("app_engage_created", d9.SYSTEM, new HashMap(), map, null);
                            z4 z4Var = (z4) z3.G.getValue();
                            z4Var.getClass();
                            z4Var.a(context, c9Var, null);
                        } catch (Exception e) {
                            qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error"), new LogTag[]{b}, e);
                        }
                    }
                }
                if (g7Var.e) {
                    long j2 = 0;
                    for (c0 c0Var2 : fe.b.a(context).a(g7Var.a)) {
                        j2 += c0Var2.c - c0Var2.b;
                    }
                    if (j2 > 0) {
                    }
                }
                a(context, g7Var.a);
            }
        }
    }

    public static void a(Context context, String str) {
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(str, str.hashCode() + 4367);
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error"), new LogTag[]{b}, e);
        }
    }

    public static int a() {
        return Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
    }
}
