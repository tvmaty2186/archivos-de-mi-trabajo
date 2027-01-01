package defpackage;

import android.os.SystemClock;
import android.os.Trace;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zoa {
    public static final String z;
    public final mx6 b;
    public final ooa e;
    public final ReactApplicationContext f;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public long y;
    public final int[] a = new int[4];
    public final Object c = new Object();
    public final Object d = new Object();
    public ArrayList g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f4751h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f4752i = new ArrayList();
    public ArrayDeque j = new ArrayDeque();
    public boolean k = false;
    public boolean l = false;
    public boolean m = false;

    static {
        LegacyArchitectureLogLevel.ERROR.getClass();
        z = zoa.class.getSimpleName();
    }

    public zoa(ReactApplicationContext reactApplicationContext, mx6 mx6Var, int i2) {
        this.b = mx6Var;
        this.e = new ooa(this, reactApplicationContext, i2 == -1 ? 8 : i2);
        this.f = reactApplicationContext;
    }

    public final void a(int i2, long j, long j2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        new ArrayList().add("batchId: " + String.valueOf(i2));
        Trace.beginSection(rv.r0("UIViewOperationQueue.dispatchViewUpdates"));
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            ArrayDeque arrayDeque = null;
            if (this.g.isEmpty()) {
                arrayList = null;
            } else {
                ArrayList arrayList3 = this.g;
                this.g = new ArrayList();
                arrayList = arrayList3;
            }
            if (this.f4751h.isEmpty()) {
                arrayList2 = null;
            } else {
                ArrayList arrayList4 = this.f4751h;
                this.f4751h = new ArrayList();
                arrayList2 = arrayList4;
            }
            synchronized (this.d) {
                try {
                    if (!this.j.isEmpty()) {
                        arrayDeque = this.j;
                        this.j = new ArrayDeque();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            hoa hoaVar = new hoa(this, i2, arrayList, arrayDeque, arrayList2, j, j2, jUptimeMillis, jCurrentThreadTimeMillis);
            new ArrayList().add("batchId: " + String.valueOf(i2));
            Trace.beginSection(rv.r0("acquiring mDispatchRunnablesLock"));
            synchronized (this.c) {
                Trace.endSection();
                this.f4752i.add(hoaVar);
            }
            if (!this.k) {
                UiThreadUtil.runOnUiThread(new ej3(this, this.f, 1));
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final void b(qba qbaVar, int i2, String str, bl8 bl8Var) {
        synchronized (this.d) {
            this.x++;
            this.j.addLast(new koa(this, qbaVar, i2, str, bl8Var));
        }
    }

    public final void c() {
        if (this.l) {
            xi3.o("ReactNative", "Not flushing pending UI operations because of previously thrown Exception");
            return;
        }
        synchronized (this.c) {
            if (this.f4752i.isEmpty()) {
                return;
            }
            ArrayList arrayList = this.f4752i;
            this.f4752i = new ArrayList();
            long jUptimeMillis = SystemClock.uptimeMillis();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((Runnable) obj).run();
            }
            if (this.m) {
                this.u = SystemClock.uptimeMillis() - jUptimeMillis;
                this.v = this.n;
                this.m = false;
                rv.e(0, "batchedExecutionTime");
                rv.F(0, "batchedExecutionTime");
            }
            this.n = 0L;
        }
    }
}
