package com.newleaf.app.android.victor.notification;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.VictorApplication;
import defpackage.jp;
import defpackage.ki1;
import defpackage.rv;
import defpackage.vc8;
import defpackage.ws1;
import defpackage.yt9;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static Context a;
    public static Handler b;
    public static yt9 d;
    public static boolean e;
    public static final Lazy c = kotlin.a.b(new vc8(5));
    public static final Lazy f = kotlin.a.b(new vc8(6));

    public static void a(Application application) {
        application.getClass();
        String str = jp.b;
        VictorApplication victorApplication = jp.a;
        if (victorApplication == null) {
            Intrinsics.h(MimeTypes.BASE_TYPE_APPLICATION);
            throw null;
        }
        if (Intrinsics.b(str, victorApplication.getPackageName()) && !e) {
            e = true;
            a = application.getApplicationContext();
            HandlerThread handlerThread = new HandlerThread("push-broadcast-receiver");
            handlerThread.start();
            b = new Handler(handlerThread.getLooper());
            Context context = a;
            if (context != null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.newleaf.app.android.victor.work_action");
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.TIME_SET");
                try {
                    if (Build.VERSION.SDK_INT >= 33) {
                        context.registerReceiver((PushWorkManage$broadcastReceiver$2$1) f.getValue(), intentFilter, null, b, 4);
                    } else {
                        context.registerReceiver((PushWorkManage$broadcastReceiver$2$1) f.getValue(), intentFilter, null, b);
                    }
                } catch (Exception unused) {
                    rv.C("ForegroundService", "initBroadcastReceiver error");
                }
            }
            a.d();
        }
    }

    public static void b() {
        Context context = a;
        if (context == null) {
            return;
        }
        yt9 yt9Var = d;
        if (yt9Var == null || !yt9Var.isActive()) {
            d = ki1.C((ws1) c.getValue(), null, null, new PushWorkManage$sendAlarm$1(context, null), 3);
        }
    }
}
