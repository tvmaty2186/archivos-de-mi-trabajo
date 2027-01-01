package com.newleaf.app.android.victor.common;

import android.app.Activity;
import android.os.Bundle;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import defpackage.abc;
import defpackage.fa4;
import defpackage.fl9;
import defpackage.ji4;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.mb1;
import defpackage.os1;
import defpackage.ow2;
import defpackage.tr;
import defpackage.xh5;
import defpackage.yt9;
import java.util.LinkedHashMap;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements fl9 {
    public static int b = 0;
    public static yt9 c = null;
    public static yt9 d = null;
    public static yt9 e = null;
    public static xh5 f = null;
    public static yt9 g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f1924h = true;
    public static final c a = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ji4 f1925i = new ji4(os1.a);

    @Override // defpackage.fl9
    public final void onActivityCreated(Activity activity) {
        activity.getClass();
    }

    @Override // defpackage.fl9
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
    }

    @Override // defpackage.fl9
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
    }

    @Override // defpackage.fl9
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
    }

    @Override // defpackage.fl9
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    @Override // defpackage.fl9
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
        int i2 = b + 1;
        b = i2;
        if (i2 == 1) {
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            String str = cVar.l;
            if (str == null || str.length() == 0) {
                String strValueOf = String.valueOf((int) (((Math.random() * 9.0d) + 1.0d) * 1.0E7d));
                cVar.l = strValueOf;
                mb1.b(new tr(null, null, strValueOf == null ? "" : strValueOf, 59, null, null, null));
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iNextInt = new Random().nextInt(899999) + DefaultOggSeeker.MATCH_BYTE_RANGE;
            StringBuilder sb = new StringBuilder();
            sb.append(jCurrentTimeMillis);
            sb.append(iNextInt);
            linkedHashMap.put("session_id", sb.toString());
            linkedHashMap.put(TrackingParamKeys.FRONT_BACK_TYPE, 1);
            cVar.v0("m_session_get", "", linkedHashMap);
            ji4 ji4Var = f1925i;
            if (c == null && d == null) {
                ki1.C(fa4.a, ji4Var, null, new HeartBeatManager$startHeartBeat$2(null), 2);
            }
            if (e == null) {
                f1924h = false;
                yt9 yt9VarC = ki1.C(abc.b(ow2.a), null, null, new HeartBeatManager$startHeartBeat$3(null), 3);
                e = yt9VarC;
                yt9VarC.start();
            }
            xh5 xh5VarC = f;
            if (xh5VarC == null) {
                xh5VarC = ki1.C(abc.b(ow2.a), null, null, new HeartBeatManager$startHeartBeat$4(null), 3);
            }
            f = xh5VarC;
            if (g == null) {
                yt9 yt9VarC2 = ki1.C(abc.b(ow2.a), ji4Var, null, new HeartBeatManager$startHeartBeat$5(null), 2);
                g = yt9VarC2;
                yt9VarC2.start();
            }
        }
    }

    @Override // defpackage.fl9
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
        int i2 = b - 1;
        b = i2;
        if (i2 == 0) {
            com.newleaf.app.android.victor.deeplink.b.I.s = true;
            try {
                yt9 yt9Var = c;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                yt9 yt9Var2 = d;
                if (yt9Var2 != null) {
                    yt9Var2.h(null);
                }
                yt9 yt9Var3 = e;
                if (yt9Var3 != null) {
                    yt9Var3.h(null);
                }
                xh5 xh5Var = f;
                if (xh5Var != null) {
                    xh5Var.h(null);
                }
                yt9 yt9Var4 = g;
                if (yt9Var4 != null) {
                    yt9Var4.h(null);
                }
                f = null;
                c = null;
                d = null;
                f1924h = true;
                e = null;
                g = null;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
