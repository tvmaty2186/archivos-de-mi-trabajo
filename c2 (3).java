package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJConnectListener;
import com.tapjoy.TapjoyLog;
import com.tapjoy.TapjoyUtil;
import defpackage.h2c;
import defpackage.iub;
import java.util.Hashtable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class c2 {
    public final ReentrantLock a;
    public final Condition b;
    public final ExecutorService c;
    public volatile int d;
    public TJConnectListener e;
    public b2 f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public y1 f2475h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public y1 f2476i;
    public String j;
    public boolean k;

    public c2() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.a = reentrantLock;
        this.b = reentrantLock.newCondition();
        this.c = Executors.newSingleThreadExecutor();
        this.d = 1;
        this.g = 1000L;
    }

    public final boolean a(Context context, String str, Hashtable hashtable, TJConnectListener tJConnectListener) {
        boolean zA;
        this.a.lock();
        this.k = false;
        try {
            if (this.e == null) {
                this.e = tJConnectListener;
            }
            y1 y1Var = new y1((t1) this, context, str, hashtable);
            int iA = y.a(this.d);
            if (iA == 0) {
                this.f2475h = y1Var;
                p.b.addObserver(new w1((t1) this));
                Context context2 = y1Var.a;
                x1 x1Var = new x1((t1) this);
                u1 u1Var = ((t1) this).l;
                int i2 = u1Var.d;
                if (i2 > 5) {
                    zA = false;
                } else {
                    u1Var.d = i2 + 1;
                    zA = super/*com.tapjoy.internal.s1*/.a(context2, str, hashtable, x1Var);
                }
                if (!zA) {
                    this.a.unlock();
                    return false;
                }
                a(2);
                this.a.unlock();
                return true;
            }
            if (iA == 1 || iA == 2) {
                this.f2476i = y1Var;
                this.a.unlock();
                return true;
            }
            if (iA == 3) {
                this.f2476i = y1Var;
                this.a.lock();
                try {
                    this.g = 1000L;
                    this.b.signal();
                    this.a.unlock();
                    return true;
                } finally {
                    this.a.unlock();
                }
            }
            if (iA == 4) {
                c();
                this.a.unlock();
                return true;
            }
            if (iA != 5) {
                a(1);
                this.a.unlock();
                return false;
            }
            String str2 = this.j;
            if (str2 == null || str2.isEmpty()) {
                c();
            } else {
                b(-1, this.j);
            }
            this.a.unlock();
            return true;
        } catch (Throwable th) {
            this.a.unlock();
            throw th;
        }
    }

    public final /* synthetic */ void b() {
        TJConnectListener tJConnectListener = this.e;
        if (tJConnectListener != null) {
            tJConnectListener.onConnectSuccess();
            this.e = null;
        }
    }

    public final void c(int i2, String str) {
        if (this.d == 3 && this.k) {
            return;
        }
        this.k = true;
        TapjoyUtil.runOnMainThread(new h2c(this, i2, str));
    }

    public final void b(int i2, String str) {
        TapjoyUtil.runOnMainThread(new h2c(this, str, i2));
    }

    public final void c() {
        TapjoyUtil.runOnMainThread(new iub(this, 15));
    }

    public final void a(int i2) {
        this.a.lock();
        try {
            this.d = i2;
        } finally {
            this.a.unlock();
        }
    }

    public final y1 a() {
        this.a.lock();
        try {
            y1 y1Var = this.f2476i;
            if (y1Var != null) {
                this.f2475h = y1Var;
                this.f2476i = null;
            }
            return this.f2475h;
        } finally {
            this.a.unlock();
        }
    }

    public final /* synthetic */ void a(int i2, String str) {
        TJConnectListener tJConnectListener = this.e;
        if (tJConnectListener != null) {
            tJConnectListener.onConnectFailure(i2, str);
        }
    }

    public final /* synthetic */ void a(String str, int i2) {
        if (this.e != null && str != null && !str.isEmpty()) {
            this.e.onConnectSuccess();
            this.e.onConnectWarning(i2, str);
        } else {
            TJConnectListener tJConnectListener = this.e;
            if (tJConnectListener != null) {
                tJConnectListener.onConnectSuccess();
            }
        }
    }

    public final void a(long j) {
        this.a.lock();
        try {
            a(4);
            if (this.b.await(j, TimeUnit.MILLISECONDS)) {
                this.g = 1000L;
            }
        } catch (InterruptedException e) {
            TapjoyLog.d(e.getMessage());
        } finally {
            a(3);
            this.a.unlock();
        }
    }
}
