package com.appsflyer;

import android.content.SharedPreferences;
import android.support.v4.media.session.PlaybackStateCompat;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.FlushReason;
import com.facebook.appevents.h;
import com.facebook.appevents.t;
import com.facebook.g;
import com.facebook.internal.g0;
import com.facebook.internal.i;
import com.facebook.internal.i0;
import com.facebook.internal.q;
import com.facebook.internal.t0;
import com.facebook.internal.v;
import com.facebook.internal.w;
import com.facebook.m;
import com.moloco.sdk.acm.eventprocessing.d;
import com.moloco.sdk.acm.eventprocessing.m$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.K$c;
import defpackage.ki1;
import defpackage.st1;
import java.io.File;
import java.util.PriorityQueue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Condition condition;
        long j;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                AFLogger.getMonetizationNetwork((Function1) obj);
                return;
            case 1:
                ((m) obj).b();
                return;
            case 2:
                FlushReason flushReason = (FlushReason) obj;
                if (st1.a.contains(h.class)) {
                    return;
                }
                try {
                    flushReason.getClass();
                    h.d(flushReason);
                    return;
                } catch (Throwable th) {
                    st1.a(h.class, th);
                    return;
                }
            case 3:
                String str = (String) obj;
                if (st1.a.contains(t.class)) {
                    return;
                }
                try {
                    str.getClass();
                    if (!t.c.get()) {
                        t.a.b();
                    }
                    SharedPreferences sharedPreferences = t.b;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString("com.facebook.appevents.UserDataStore.internalUserData", str).apply();
                        return;
                    } else {
                        Intrinsics.h("sharedPreferences");
                        throw null;
                    }
                } catch (Throwable th2) {
                    st1.a(t.class, th2);
                    return;
                }
            case 4:
                q.g((q) obj);
                return;
            case 5:
                v vVar = (v) obj;
                vVar.a.c(w.b(vVar.b));
                return;
            case 6:
                i0 i0Var = (i0) obj;
                Condition condition2 = i0Var.e;
                ReentrantLock reentrantLock = i0Var.d;
                reentrantLock.lock();
                int i3 = 0;
                try {
                    i0Var.c = false;
                    Unit unit = Unit.a;
                    reentrantLock.unlock();
                    try {
                        g gVar = t0.d;
                        g.o(LoggingBehavior.CACHE, "i0", "trim started");
                        PriorityQueue priorityQueue = new PriorityQueue();
                        File[] fileArrListFiles = i0Var.b.listFiles(i.b);
                        long length = 0;
                        if (fileArrListFiles != null) {
                            int length2 = fileArrListFiles.length;
                            j = 0;
                            while (i3 < length2) {
                                File file = fileArrListFiles[i3];
                                file.getClass();
                                g0 g0Var = new g0(file);
                                priorityQueue.add(g0Var);
                                g gVar2 = t0.d;
                                LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                                StringBuilder sb = new StringBuilder();
                                sb.append("  trim considering time=");
                                File[] fileArr = fileArrListFiles;
                                condition = condition2;
                                try {
                                    sb.append(Long.valueOf(g0Var.b));
                                    sb.append(" name=");
                                    sb.append(file.getName());
                                    g.o(loggingBehavior, "i0", sb.toString());
                                    length += file.length();
                                    j++;
                                    i3++;
                                    fileArrListFiles = fileArr;
                                    condition2 = condition;
                                } catch (Throwable th3) {
                                    th = th3;
                                    reentrantLock.lock();
                                    try {
                                        condition.signalAll();
                                        Unit unit2 = Unit.a;
                                        throw th;
                                    } finally {
                                        reentrantLock.unlock();
                                    }
                                }
                            }
                            condition = condition2;
                        } else {
                            condition = condition2;
                            j = 0;
                        }
                        while (true) {
                            if (length <= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED && j <= 1024) {
                                reentrantLock.lock();
                                try {
                                    condition.signalAll();
                                    Unit unit3 = Unit.a;
                                    return;
                                } finally {
                                    reentrantLock.unlock();
                                }
                            }
                            File file2 = ((g0) priorityQueue.remove()).a;
                            g gVar3 = t0.d;
                            g.o(LoggingBehavior.CACHE, "i0", "  trim removing " + file2.getName());
                            length -= file2.length();
                            j += -1;
                            file2.delete();
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        condition = condition2;
                    }
                } catch (Throwable th5) {
                    reentrantLock.unlock();
                    throw th5;
                }
                break;
            case 7:
                d dVar = (d) obj;
                ki1.C(dVar.d, null, null, new m$b(dVar, null), 3);
                return;
            case 8:
                K$c.a.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.m) obj);
                return;
            case 9:
                Function0 function0 = (Function0) obj;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            default:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b.d((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b) obj);
                return;
        }
    }
}
