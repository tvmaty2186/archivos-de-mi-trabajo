package defpackage;

import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.publisher.e0;
import com.moloco.sdk.publisher.AdFormatType;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class e62 implements e0 {
    public long a;
    public long b;
    public Serializable c;

    public e62(AdFormatType adFormatType, long j) {
        adFormatType.getClass();
        this.c = adFormatType;
        this.a = j;
        d33.b.getClass();
        this.b = 0L;
    }

    public long a() {
        long j = this.a;
        long jI = d33.i(j, d33.m(this.b));
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "AdCreateLoadTimeoutManager", ((AdFormatType) this.c) + " timeout: " + ((Object) d33.l(j)) + ", create ad duration: " + ((Object) d33.l(this.b)) + ". Return value: " + ((Object) d33.l(jI)), false, 4, null);
        return jI;
    }

    public synchronized Object b(Object obj) {
        c36 c36Var;
        c36Var = (c36) ((LinkedHashMap) this.c).get(obj);
        return c36Var != null ? c36Var.a : null;
    }

    public int c(Object obj) {
        return 1;
    }

    public synchronized Object e(Object obj, Object obj2) {
        int iC = c(obj2);
        long j = iC;
        if (j >= this.a) {
            d(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.b += j;
        }
        c36 c36Var = (c36) ((LinkedHashMap) this.c).put(obj, obj2 == null ? null : new c36(obj2, iC));
        if (c36Var != null) {
            this.b -= (long) c36Var.b;
            if (!c36Var.a.equals(obj2)) {
                d(obj, c36Var.a);
            }
        }
        g(this.a);
        return c36Var != null ? c36Var.a : null;
    }

    public void f(Exception exc) {
        boolean z;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == C.TIME_UNSET) {
            synchronized (i62.j0) {
                z = i62.l0 > 0;
            }
            if (!z) {
                this.a = 200 + jElapsedRealtime;
            }
        }
        long j = this.a;
        if (j == C.TIME_UNSET || jElapsedRealtime < j) {
            this.b = jElapsedRealtime + 50;
            return;
        }
        Exception exc2 = (Exception) this.c;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = (Exception) this.c;
        this.c = null;
        this.a = C.TIME_UNSET;
        this.b = C.TIME_UNSET;
        throw exc3;
    }

    public synchronized void g(long j) {
        while (this.b > j) {
            Iterator it = ((LinkedHashMap) this.c).entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            c36 c36Var = (c36) entry.getValue();
            this.b -= (long) c36Var.b;
            Object key = entry.getKey();
            it.remove();
            d(key, c36Var.a);
        }
    }

    public e62(long j) {
        this.c = new LinkedHashMap(100, 0.75f, true);
        this.a = j;
    }

    public e62() {
        this.a = C.TIME_UNSET;
        this.b = C.TIME_UNSET;
    }

    public void d(Object obj, Object obj2) {
    }

    @Override // com.moloco.sdk.internal.publisher.e0
    public void a(long j, long j2) {
        this.b = rv.q0(j2 - j, DurationUnit.MILLISECONDS);
    }
}
