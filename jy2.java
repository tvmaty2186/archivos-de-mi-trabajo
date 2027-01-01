package defpackage;

import com.liulishuo.okdownload.core.exception.InterruptException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class jy2 implements Runnable {
    public static final ThreadPoolExecutor q = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), new ce3(1, "OkDownload Cancel Block"));
    public final int a;
    public final pz2 b;
    public final vr0 c;
    public final hy2 d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3444i;
    public volatile my2 j;
    public long k;
    public volatile Thread l;
    public final zr0 n;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public int g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3443h = 0;
    public final AtomicBoolean o = new AtomicBoolean(false);
    public final c6 p = new c6(this, 18);
    public final pz m = fd7.c().b;

    public jy2(int i2, pz2 pz2Var, vr0 vr0Var, hy2 hy2Var, zr0 zr0Var) {
        this.a = i2;
        this.b = pz2Var;
        this.d = hy2Var;
        this.c = vr0Var;
        this.n = zr0Var;
    }

    public final void a() {
        long j = this.k;
        if (j == 0) {
            return;
        }
        ((ny0) this.m.a).k(this.b, this.a, j);
        this.k = 0L;
    }

    public final synchronized my2 c() {
        try {
            if (this.d.c()) {
                throw InterruptException.SIGNAL;
            }
            if (this.j == null) {
                String str = this.d.a;
                if (str == null) {
                    str = this.c.b;
                }
                this.j = fd7.c().d.a(str);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.j;
    }

    public final ky2 d() {
        if (this.d.c()) {
            throw InterruptException.SIGNAL;
        }
        int i2 = this.g;
        this.g = i2 + 1;
        return ((p35) this.e.get(i2)).a(this);
    }

    public final long e() throws InterruptException {
        if (this.d.c()) {
            throw InterruptException.SIGNAL;
        }
        int i2 = this.f3443h;
        this.f3443h = i2 + 1;
        return ((q35) this.f.get(i2)).b(this);
    }

    public final synchronized void f() {
        try {
            if (this.j != null) {
                this.j.release();
                Objects.toString(this.j);
                int i2 = this.b.b;
            }
            this.j = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void g() throws InterruptException {
        pz pzVar = fd7.c().b;
        gy8 gy8Var = new gy8();
        wr0 wr0Var = new wr0();
        ArrayList arrayList = this.e;
        arrayList.add(gy8Var);
        arrayList.add(wr0Var);
        arrayList.add(new hy0(1));
        arrayList.add(new hy0(0));
        this.g = 0;
        ky2 ky2VarD = d();
        hy2 hy2Var = this.d;
        if (hy2Var.c()) {
            throw InterruptException.SIGNAL;
        }
        ny0 ny0Var = (ny0) pzVar.a;
        long j = this.f3444i;
        pz2 pz2Var = this.b;
        int i2 = this.a;
        ny0Var.f(pz2Var, i2, j);
        nk3 nk3Var = new nk3(i2, ky2VarD.j(), hy2Var.b(), pz2Var);
        ArrayList arrayList2 = this.f;
        arrayList2.add(gy8Var);
        arrayList2.add(wr0Var);
        arrayList2.add(nk3Var);
        this.f3443h = 0;
        ((ny0) pzVar.a).j(pz2Var, i2, e());
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.o.get()) {
            throw new IllegalAccessError("The chain has been finished!");
        }
        this.l = Thread.currentThread();
        try {
            g();
        } catch (IOException unused) {
        } finally {
            this.o.set(true);
            q.execute(this.p);
        }
    }
}
