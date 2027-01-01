package io.bidmachine.rendering.internal.detector.brokencreative;

import android.view.View;
import defpackage.ah4;
import defpackage.dd1;
import defpackage.e2c;
import defpackage.k0c;
import defpackage.ls0;
import defpackage.os0;
import defpackage.qza;
import defpackage.wxb;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b {
    public final int a;
    public final String b;
    public final os0 c;
    public final qza d;
    public final Lazy e;
    public final CopyOnWriteArrayList f;
    public final AtomicBoolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f3248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f3249i;
    public final Object j;
    public volatile long k;
    public wxb l;

    public b(int i2, String str, os0 os0Var, qza qzaVar) {
        str.getClass();
        os0Var.getClass();
        qzaVar.getClass();
        this.a = i2;
        this.b = str;
        this.c = os0Var;
        this.d = qzaVar;
        this.e = kotlin.a.b(a.c.a);
        this.f = new CopyOnWriteArrayList();
        this.g = new AtomicBoolean(false);
        this.f3248h = new AtomicBoolean(false);
        this.f3249i = new AtomicBoolean(false);
        this.j = new Object();
    }

    public final void a(View view) {
        e2c e2cVar;
        if (this.f3249i.get() || this.f3248h.get()) {
            return;
        }
        synchronized (this.j) {
            try {
                if (!this.g.compareAndSet(false, true)) {
                    return;
                }
                ArrayList arrayList = this.c.g;
                ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        if (arrayList2.isEmpty()) {
                            return;
                        }
                        this.k = System.currentTimeMillis();
                        this.l = new wxb(view, ((ah4) this.e.getValue()).a, this.c.b, arrayList2, new a.d(this));
                        d();
                        Unit unit = Unit.a;
                        return;
                    }
                    Object obj = arrayList.get(i2);
                    i2++;
                    ls0 ls0Var = (ls0) obj;
                    ls0Var.getClass();
                    int i3 = k0c.a[ls0Var.a.ordinal()];
                    if (i3 == 1) {
                        e2cVar = new e2c(ls0Var, 1);
                    } else if (i3 == 2) {
                        e2cVar = new e2c(ls0Var, 0);
                    } else {
                        if (i3 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        e2cVar = new e2c(ls0Var, 2);
                    }
                    arrayList2.add(e2cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        return (!this.g.get() || this.f3249i.get() || this.f3248h.get()) ? false : true;
    }

    public final void c() {
        synchronized (this.j) {
            wxb wxbVar = this.l;
            if (wxbVar != null) {
                ah4 ah4Var = (ah4) this.e.getValue();
                ah4Var.getClass();
                ah4Var.c(wxbVar, true);
            }
        }
    }

    public final void d() {
        synchronized (this.j) {
            c();
            if (b()) {
                wxb wxbVar = this.l;
                if (wxbVar != null) {
                    ((ah4) this.e.getValue()).a(wxbVar, this.c.a);
                }
            }
        }
    }

    public final void e() {
        synchronized (this.j) {
            this.g.set(false);
            c();
            this.l = null;
            Unit unit = Unit.a;
        }
    }
}
