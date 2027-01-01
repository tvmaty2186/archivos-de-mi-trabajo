package defpackage;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.b;
import com.bumptech.glide.load.engine.c;
import com.bumptech.glide.load.engine.d;
import com.bumptech.glide.request.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class m93 implements vj3 {
    public static final mk3 v = new mk3(10);
    public final c c;
    public final l38 d;
    public final c f;
    public final l94 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l94 f3625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l94 f3626i;
    public n93 k;
    public boolean l;
    public boolean m;
    public fw8 n;
    public DataSource o;
    public boolean p;
    public GlideException q;
    public boolean r;
    public p93 s;
    public b t;
    public volatile boolean u;
    public final l93 a = new l93(new ArrayList(2), 0);
    public final ov9 b = new ov9();
    public final AtomicInteger j = new AtomicInteger();
    public final mk3 e = v;

    public m93(l94 l94Var, l94 l94Var2, l94 l94Var3, l94 l94Var4, c cVar, c cVar2, i93 i93Var) {
        this.g = l94Var;
        this.f3625h = l94Var2;
        this.f3626i = l94Var4;
        this.f = cVar;
        this.c = cVar2;
        this.d = i93Var;
    }

    public final synchronized void a(a aVar, Executor executor) {
        try {
            this.b.a();
            ((ArrayList) this.a.b).add(new k93(aVar, executor));
            int i2 = 1;
            if (this.p) {
                c(1);
                executor.execute(new d(this, aVar, i2));
            } else if (this.r) {
                c(1);
                executor.execute(new d(this, aVar, 0));
            } else {
                in7.m("Cannot add callbacks to a cancelled EngineJob", !this.u);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b() {
        p93 p93Var;
        synchronized (this) {
            try {
                this.b.a();
                in7.m("Not yet complete!", d());
                int iDecrementAndGet = this.j.decrementAndGet();
                in7.m("Can't decrement below 0", iDecrementAndGet >= 0);
                if (iDecrementAndGet == 0) {
                    p93Var = this.s;
                    e();
                } else {
                    p93Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (p93Var != null) {
            p93Var.c();
        }
    }

    public final synchronized void c(int i2) {
        p93 p93Var;
        in7.m("Not yet complete!", d());
        if (this.j.getAndAdd(i2) == 0 && (p93Var = this.s) != null) {
            p93Var.b();
        }
    }

    public final boolean d() {
        return this.r || this.p || this.u;
    }

    public final synchronized void e() {
        boolean zB;
        if (this.k == null) {
            throw new IllegalArgumentException();
        }
        ((ArrayList) this.a.b).clear();
        this.k = null;
        this.s = null;
        this.n = null;
        this.r = false;
        this.u = false;
        this.p = false;
        b bVar = this.t;
        y20 y20Var = bVar.g;
        synchronized (y20Var) {
            y20Var.a = true;
            zB = y20Var.b();
        }
        if (zB) {
            bVar.l();
        }
        this.t = null;
        this.q = null;
        this.o = null;
        this.d.d(this);
    }

    @Override // defpackage.vj3
    public final ov9 f() {
        return this.b;
    }

    public final synchronized void g(a aVar) {
        try {
            this.b.a();
            ((ArrayList) this.a.b).remove(new k93(aVar, lu0.f3599h));
            if (((ArrayList) this.a.b).isEmpty()) {
                if (!d()) {
                    this.u = true;
                    b bVar = this.t;
                    bVar.C = true;
                    k12 k12Var = bVar.A;
                    if (k12Var != null) {
                        k12Var.cancel();
                    }
                    c cVar = this.f;
                    n93 n93Var = this.k;
                    synchronized (cVar) {
                        v12 v12Var = cVar.a;
                        v12Var.getClass();
                        HashMap map = v12Var.a;
                        if (this == map.get(n93Var)) {
                            map.remove(n93Var);
                        }
                    }
                }
                if (this.p || this.r) {
                    if (this.j.get() == 0) {
                        e();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
