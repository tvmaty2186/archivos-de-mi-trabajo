package com.facebook.appevents;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookRequestError;
import com.facebook.LoggingBehavior;
import com.facebook.internal.a0;
import com.facebook.internal.c0;
import com.facebook.internal.r0;
import com.facebook.j0;
import com.facebook.q0;
import com.facebook.t0;
import com.moloco.sdk.internal.publisher.w;
import defpackage.a2c;
import defpackage.bw;
import defpackage.kc1;
import defpackage.oz8;
import defpackage.st1;
import defpackage.tv;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static ScheduledFuture c;
    public static volatile com.facebook.h a = new com.facebook.h(2);
    public static final ScheduledExecutorService b = Executors.newSingleThreadScheduledExecutor();
    public static final com.appsflyer.internal.n d = new com.appsflyer.internal.n(2);

    public static final q0 a(AccessTokenAppIdPair accessTokenAppIdPair, s sVar, boolean z, oz8 oz8Var) {
        if (!st1.a.contains(h.class)) {
            try {
                String applicationId = accessTokenAppIdPair.getApplicationId();
                a0 a0VarK = c0.k(applicationId, false);
                String str = q0.j;
                q0 q0VarT = com.facebook.g.t(null, String.format("%s/activities", Arrays.copyOf(new Object[]{applicationId}, 1)), null, null);
                q0VarT.f929i = true;
                Bundle bundle = q0VarT.d;
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putString(AccessToken.ACCESS_TOKEN_KEY, accessTokenAppIdPair.getAccessTokenString());
                w.l();
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = k.c;
                r0.a(new com.facebook.l(4));
                String string = j0.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("install_referrer", null);
                if (string != null) {
                    bundle.putString("install_referrer", string);
                }
                q0VarT.d = bundle;
                int iD = sVar.d(q0VarT, j0.a(), a0VarK != null ? a0VarK.a : false, z);
                if (iD != 0) {
                    oz8Var.a += iD;
                    q0VarT.j(new com.facebook.i(accessTokenAppIdPair, q0VarT, sVar, oz8Var, 1));
                    return q0VarT;
                }
            } catch (Throwable th) {
                st1.a(h.class, th);
                return null;
            }
        }
        return null;
    }

    public static final ArrayList b(com.facebook.h hVar, oz8 oz8Var) {
        s sVar;
        if (st1.a.contains(h.class)) {
            return null;
        }
        try {
            hVar.getClass();
            boolean zG = j0.g(j0.a());
            ArrayList arrayList = new ArrayList();
            for (AccessTokenAppIdPair accessTokenAppIdPair : hVar.c()) {
                synchronized (hVar) {
                    accessTokenAppIdPair.getClass();
                    sVar = (s) ((HashMap) hVar.a).get(accessTokenAppIdPair);
                }
                if (sVar == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                q0 q0VarA = a(accessTokenAppIdPair, sVar, zG, oz8Var);
                if (q0VarA != null) {
                    arrayList.add(q0VarA);
                    if (tv.I()) {
                        bw.c(q0VarA);
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            st1.a(h.class, th);
            return null;
        }
    }

    public static final void c(FlushReason flushReason) {
        if (st1.a.contains(h.class)) {
            return;
        }
        try {
            flushReason.getClass();
            b.execute(new com.appsflyer.a(flushReason, 2));
        } catch (Throwable th) {
            st1.a(h.class, th);
        }
    }

    public static final void d(FlushReason flushReason) {
        if (st1.a.contains(h.class)) {
            return;
        }
        try {
            flushReason.getClass();
            a.a(g.p());
            try {
                oz8 oz8VarF = f(flushReason, a);
                if (oz8VarF != null) {
                    Intent intent = new Intent("com.facebook.sdk.APP_EVENTS_FLUSHED");
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_NUM_EVENTS_FLUSHED", oz8VarF.a);
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_FLUSH_RESULT", (FlushResult) oz8VarF.b);
                    kc1.c(j0.a()).h(intent);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            st1.a(h.class, th);
        }
    }

    public static final void e(AccessTokenAppIdPair accessTokenAppIdPair, q0 q0Var, t0 t0Var, s sVar, oz8 oz8Var) {
        FlushResult flushResult;
        if (st1.a.contains(h.class)) {
            return;
        }
        try {
            t0Var.getClass();
            FacebookRequestError facebookRequestError = t0Var.c;
            FlushResult flushResult2 = FlushResult.SUCCESS;
            if (facebookRequestError == null) {
                flushResult = flushResult2;
            } else if (facebookRequestError.getErrorCode() == -1) {
                flushResult = FlushResult.NO_CONNECTIVITY;
            } else {
                String.format("Failed:\n  Response: %s\n  Error %s", Arrays.copyOf(new Object[]{t0Var.toString(), facebookRequestError.toString()}, 2));
                flushResult = FlushResult.SERVER_ERROR;
            }
            j0.i(LoggingBehavior.APP_EVENTS);
            sVar.b(facebookRequestError != null);
            FlushResult flushResult3 = FlushResult.NO_CONNECTIVITY;
            if (flushResult == flushResult3) {
                j0.d().execute(new a2c(5, accessTokenAppIdPair, sVar));
            }
            if (flushResult == flushResult2 || ((FlushResult) oz8Var.b) == flushResult3) {
                return;
            }
            flushResult.getClass();
            oz8Var.b = flushResult;
        } catch (Throwable th) {
            st1.a(h.class, th);
        }
    }

    public static final oz8 f(FlushReason flushReason, com.facebook.h hVar) {
        if (!st1.a.contains(h.class)) {
            try {
                flushReason.getClass();
                hVar.getClass();
                oz8 oz8Var = new oz8();
                oz8Var.b = FlushResult.SUCCESS;
                ArrayList arrayListB = b(hVar, oz8Var);
                if (!arrayListB.isEmpty()) {
                    com.facebook.g gVar = com.facebook.internal.t0.d;
                    com.facebook.g.p(LoggingBehavior.APP_EVENTS, "com.facebook.appevents.h", "Flushing %d events due to %s.", Integer.valueOf(oz8Var.a), flushReason.toString());
                    int size = arrayListB.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayListB.get(i2);
                        i2++;
                        ((q0) obj).c();
                    }
                    return oz8Var;
                }
            } catch (Throwable th) {
                st1.a(h.class, th);
                return null;
            }
        }
        return null;
    }
}
