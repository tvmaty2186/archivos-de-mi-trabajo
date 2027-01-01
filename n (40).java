package com.appsflyer.internal;

import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.AppEventsLogger$FlushBehavior;
import com.facebook.appevents.FlushReason;
import com.facebook.internal.c0;
import com.facebook.internal.y0;
import com.facebook.internal.z0;
import defpackage.st1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements Runnable {
    public final /* synthetic */ int a;

    public /* synthetic */ n(int i2) {
        this.a = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set setC = null;
        switch (this.a) {
            case 0:
                AFj1sSDK.getMonetizationNetwork();
                return;
            case 1:
                com.facebook.appevents.c.a();
                return;
            case 2:
                if (st1.a.contains(com.facebook.appevents.h.class)) {
                    return;
                }
                try {
                    com.facebook.appevents.h.c = null;
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = com.facebook.appevents.k.c;
                    if (com.facebook.g.i() != AppEventsLogger$FlushBehavior.EXPLICIT_ONLY) {
                        com.facebook.appevents.h.d(FlushReason.TIMER);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    st1.a(com.facebook.appevents.h.class, th);
                    return;
                }
            case 3:
                if (st1.a.contains(com.facebook.appevents.h.class)) {
                    return;
                }
                try {
                    com.facebook.appevents.i.w(com.facebook.appevents.h.a);
                    com.facebook.appevents.h.a = new com.facebook.h(2);
                    return;
                } catch (Throwable th2) {
                    st1.a(com.facebook.appevents.h.class, th2);
                    return;
                }
            case 4:
                HashSet hashSet = new HashSet();
                com.facebook.h hVar = com.facebook.appevents.h.a;
                if (!st1.a.contains(com.facebook.appevents.h.class)) {
                    try {
                        setC = com.facebook.appevents.h.a.c();
                    } catch (Throwable th3) {
                        st1.a(com.facebook.appevents.h.class, th3);
                    }
                    break;
                }
                Iterator it = setC.iterator();
                while (it.hasNext()) {
                    hashSet.add(((AccessTokenAppIdPair) it.next()).getApplicationId());
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    c0.k((String) it2.next(), true);
                }
                return;
            default:
                AtomicBoolean atomicBoolean = z0.d;
                if (st1.a.contains(z0.class)) {
                    return;
                }
                try {
                    try {
                        ArrayList arrayList = z0.b;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            ((y0) obj).a(true);
                        }
                        atomicBoolean.set(false);
                        return;
                    } catch (Throwable th4) {
                        st1.a(z0.class, th4);
                        return;
                    }
                } catch (Throwable th5) {
                    atomicBoolean.set(false);
                    throw th5;
                }
        }
    }
}
