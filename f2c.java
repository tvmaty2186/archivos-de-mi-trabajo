package defpackage;

import io.bidmachine.rendering.internal.state.a;
import io.bidmachine.util.c;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class f2c {
    public final c a;
    public final AtomicBoolean b;
    public final AtomicBoolean c;
    public final AtomicBoolean d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f2732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f2733i;
    public final AtomicBoolean j;
    public final AtomicBoolean k;
    public final AtomicBoolean l;
    public final AtomicBoolean m;
    public final AtomicBoolean n;
    public final AtomicBoolean o;
    public final AtomicBoolean p;
    public final LinkedHashSet q;

    public f2c(String str) {
        str.getClass();
        this.a = new c(ij6.h(')', "AdStateImpl (", str));
        this.b = new AtomicBoolean(false);
        this.c = new AtomicBoolean(false);
        this.d = new AtomicBoolean(false);
        this.e = new AtomicBoolean(false);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f = atomicBoolean;
        this.g = new AtomicBoolean(false);
        this.f2732h = new AtomicBoolean(false);
        this.f2733i = new AtomicBoolean(false);
        this.j = new AtomicBoolean(false);
        this.k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        this.m = new AtomicBoolean(false);
        this.n = new AtomicBoolean(false);
        this.o = new AtomicBoolean(false);
        this.p = new AtomicBoolean(false);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.q = linkedHashSet;
        v1c v1cVar = new v1c(this);
        if (atomicBoolean.get()) {
            return;
        }
        synchronized (linkedHashSet) {
            linkedHashSet.add(v1cVar);
        }
    }

    public final void a(a.EnumC0481a enumC0481a) {
        synchronized (this.q) {
            try {
                Iterator it = this.q.iterator();
                while (it.hasNext()) {
                    ((yxb) it.next()).a(this, enumC0481a);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        boolean zCompareAndSet = this.c.compareAndSet(false, true);
        if (zCompareAndSet) {
            a(a.EnumC0481a.LoadingStarted);
        }
        return zCompareAndSet;
    }

    public final boolean c(boolean z) {
        boolean z2 = false;
        this.c.set(false);
        this.b.set(z);
        if (this.g.compareAndSet(false, true) && !this.f.get()) {
            z2 = true;
        }
        if (z2) {
            a(z ? a.EnumC0481a.Loaded : a.EnumC0481a.FailedToLoad);
        }
        return z2;
    }

    public final boolean d(boolean z) {
        boolean zCompareAndSet = this.m.compareAndSet(!z, z);
        if (zCompareAndSet) {
            a(z ? a.EnumC0481a.Appeared : a.EnumC0481a.Disappeared);
        }
        return zCompareAndSet;
    }

    public final boolean e() {
        return this.b.get() && !this.f.get();
    }

    public final void f() {
        this.f.set(true);
        this.b.set(false);
        this.c.set(false);
        this.d.set(false);
        this.e.set(false);
        this.g.set(false);
        this.f2732h.set(false);
        this.f2733i.set(false);
        this.j.set(false);
        this.k.set(false);
        this.l.set(false);
        this.m.set(false);
        this.n.set(false);
        this.o.set(false);
        this.p.set(false);
        a(a.EnumC0481a.Destroyed);
        synchronized (this.q) {
            this.q.clear();
            Unit unit = Unit.a;
        }
    }

    public final boolean g() {
        boolean zCompareAndSet = this.e.compareAndSet(false, true);
        if (zCompareAndSet) {
            a(a.EnumC0481a.CommitVisible);
        }
        return zCompareAndSet;
    }

    public final boolean h() {
        boolean zCompareAndSet = this.f2733i.compareAndSet(false, true);
        if (zCompareAndSet) {
            a(a.EnumC0481a.Shown);
        }
        return zCompareAndSet;
    }
}
