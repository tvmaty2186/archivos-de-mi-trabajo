package defpackage;

import android.os.SystemClock;
import android.os.Trace;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RetryableMountingLayerException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hoa implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ ArrayDeque c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f2945h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ zoa f2946i;

    public hoa(zoa zoaVar, int i2, ArrayList arrayList, ArrayDeque arrayDeque, ArrayList arrayList2, long j, long j2, long j3, long j4) {
        this.f2946i = zoaVar;
        this.a = i2;
        this.b = arrayList;
        this.c = arrayDeque;
        this.d = arrayList2;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.f2945h = j4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zoa zoaVar = this.f2946i;
        new ArrayList().add("BatchId: " + String.valueOf(this.a));
        Trace.beginSection(rv.r0("DispatchUI"));
        try {
            try {
                long jUptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = this.b;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        moa moaVar = (moa) obj;
                        try {
                            moaVar.c();
                        } catch (RetryableMountingLayerException e) {
                            if (moaVar.a() == 0) {
                                moaVar.b();
                                zoaVar.g.add(moaVar);
                            } else {
                                ReactSoftExceptionLogger.logSoftException(zoa.z, new ReactNoCrashSoftException(e));
                            }
                        } catch (Throwable th) {
                            ReactSoftExceptionLogger.logSoftException(zoa.z, th);
                        }
                    }
                }
                ArrayDeque arrayDeque = this.c;
                if (arrayDeque != null) {
                    Iterator it = arrayDeque.iterator();
                    while (it.hasNext()) {
                        ((voa) it.next()).execute();
                    }
                }
                ArrayList arrayList2 = this.d;
                if (arrayList2 != null) {
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        ((voa) obj2).execute();
                    }
                }
                if (zoaVar.m && zoaVar.o == 0) {
                    zoaVar.o = this.e;
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    zoaVar.p = jUptimeMillis2;
                    zoaVar.q = this.f;
                    zoaVar.r = this.g;
                    zoaVar.s = jUptimeMillis;
                    zoaVar.t = jUptimeMillis2;
                    zoaVar.w = this.f2945h;
                    rv.e(0, "delayBeforeDispatchViewUpdates");
                    rv.F(0, "delayBeforeDispatchViewUpdates");
                    rv.e(0, "delayBeforeBatchRunStart");
                    rv.F(0, "delayBeforeBatchRunStart");
                }
                zoaVar.b.b();
                Trace.endSection();
            } catch (Exception e2) {
                zoaVar.l = true;
                throw e2;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }
}
