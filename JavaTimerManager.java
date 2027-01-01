package com.facebook.react.modules.core;

import android.util.SparseArray;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import defpackage.ci4;
import defpackage.di4;
import defpackage.fh8;
import defpackage.i30;
import defpackage.jh2;
import defpackage.jr0;
import defpackage.lm;
import defpackage.lm4;
import defpackage.ox2;
import defpackage.si1;
import defpackage.th5;
import defpackage.uh5;
import defpackage.vh5;
import defpackage.xn;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class JavaTimerManager implements LifecycleEventListener, di4 {
    public final ReactApplicationContext a;
    public final th5 b;
    public final fh8 c;
    public final jh2 d;
    public final Object e;
    public final Object f;
    public final SparseArray g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f934h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f935i;
    public final lm j;
    public final xn k;
    public uh5 l;
    public boolean m;
    public boolean n;
    public boolean o;
    public final PriorityQueue p;

    public JavaTimerManager(ReactApplicationContext reactApplicationContext, th5 th5Var, fh8 fh8Var, jh2 jh2Var) {
        reactApplicationContext.getClass();
        fh8Var.getClass();
        jh2Var.getClass();
        this.a = reactApplicationContext;
        this.b = th5Var;
        this.c = fh8Var;
        this.d = jh2Var;
        this.e = new Object();
        this.f = new Object();
        this.g = new SparseArray();
        int i2 = 1;
        this.f934h = new AtomicBoolean(true);
        this.f935i = new AtomicBoolean(false);
        this.j = new lm(this);
        this.k = new xn(this, i2);
        this.p = new PriorityQueue(11, new si1(new lm4(2), i2));
        reactApplicationContext.addLifecycleEventListener(this);
        WeakHashMap weakHashMap = ci4.e;
        ci4 ci4VarV = jr0.v(reactApplicationContext);
        synchronized (ci4VarV) {
            ci4VarV.a.add(this);
            Iterator it = ci4VarV.b.iterator();
            while (it.hasNext()) {
                ((Number) it.next()).intValue();
                d();
            }
        }
    }

    @Override // defpackage.di4
    public final void a(int i2) {
        WeakHashMap weakHashMap = ci4.e;
        if (jr0.v(this.a).b.isEmpty()) {
            this.f935i.set(false);
            b();
            c();
        }
    }

    public final void b() {
        WeakHashMap weakHashMap = ci4.e;
        ci4 ci4VarV = jr0.v(this.a);
        if (this.m && this.f934h.get() && ci4VarV.b.isEmpty()) {
            this.c.d(ReactChoreographer$CallbackType.TIMERS_EVENTS, this.j);
            this.m = false;
        }
    }

    public final void c() {
        if (!this.f934h.get() || this.f935i.get()) {
            return;
        }
        b();
    }

    @ox2
    public void createTimer(int i2, long j, boolean z) {
        vh5 vh5Var = new vh5(i2, (int) j, (System.nanoTime() / 1000000) + j, z);
        synchronized (this.e) {
            this.p.add(vh5Var);
            this.g.put(i2, vh5Var);
            Unit unit = Unit.a;
        }
    }

    public final void d() {
        if (this.f935i.getAndSet(true)) {
            return;
        }
        if (!this.m) {
            this.c.b(ReactChoreographer$CallbackType.TIMERS_EVENTS, this.j);
            this.m = true;
        }
        synchronized (this.f) {
            if (this.o && !this.n) {
                this.c.b(ReactChoreographer$CallbackType.IDLE_EVENT, this.k);
                this.n = true;
            }
            Unit unit = Unit.a;
        }
    }

    @ox2
    public void deleteTimer(int i2) {
        synchronized (this.e) {
            vh5 vh5Var = (vh5) this.g.get(i2);
            if (vh5Var == null) {
                return;
            }
            this.g.remove(i2);
            this.p.remove(vh5Var);
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        b();
        c();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
        this.f934h.set(true);
        b();
        c();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        this.f934h.set(false);
        if (!this.m) {
            this.c.b(ReactChoreographer$CallbackType.TIMERS_EVENTS, this.j);
            this.m = true;
        }
        synchronized (this.f) {
            if (this.o && !this.n) {
                this.c.b(ReactChoreographer$CallbackType.IDLE_EVENT, this.k);
                this.n = true;
            }
            Unit unit = Unit.a;
        }
    }

    @ox2
    public void setSendIdleEvents(boolean z) {
        synchronized (this.f) {
            this.o = z;
            Unit unit = Unit.a;
        }
        UiThreadUtil.runOnUiThread(new i30(this, z, 4));
    }
}
