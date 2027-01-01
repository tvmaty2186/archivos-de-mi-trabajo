package defpackage;

import com.facebook.binaryresource.a;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class it0 {
    public final fw2 a;
    public final ah6 b;
    public final m10 c;
    public final Executor d;
    public final Executor e;
    public final t57 f;
    public final wt9 g;

    /* JADX WARN: Multi-variable type inference failed */
    public it0(fw2 fw2Var, ah6 ah6Var, m10 m10Var, ExecutorService executorService, ExecutorService executorService2, t57 t57Var) {
        fw2Var.getClass();
        ah6Var.getClass();
        m10Var.getClass();
        executorService.getClass();
        executorService2.getClass();
        t57Var.getClass();
        this.a = fw2Var;
        this.b = ah6Var;
        this.c = m10Var;
        this.d = executorService;
        this.e = executorService2;
        this.f = t57Var;
        wt9 wt9Var = new wt9(0, (boolean) (0 == true ? 1 : 0));
        wt9Var.b = new HashMap();
        this.g = wt9Var;
    }

    public final void a() {
        this.g.N();
        try {
            d8a.a(new ht0(this, 0), this.e);
        } catch (Exception e) {
            xi3.n(e, "Failed to schedule disk-cache clear", new Object[0]);
            d8a.b(e);
        }
    }

    public final boolean b(jl9 jl9Var) {
        wt9 wt9Var = this.g;
        synchronized (wt9Var) {
            if (((HashMap) wt9Var.b).containsKey(jl9Var)) {
                o83 o83Var = (o83) ((HashMap) wt9Var.b).get(jl9Var);
                synchronized (o83Var) {
                    if (o83.p(o83Var)) {
                        return true;
                    }
                    ((HashMap) wt9Var.b).remove(jl9Var);
                    xi3.l(wt9.class, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(o83Var)), jl9Var.a, Integer.valueOf(System.identityHashCode(jl9Var)));
                }
            }
            if (this.a.e(jl9Var)) {
                return true;
            }
            t57 t57Var = this.f;
            o83 o83VarO = this.g.O(jl9Var);
            if (o83VarO != null) {
                o83VarO.close();
                xi3.k(jl9Var.a, it0.class, "Found image for %s in staging area");
                t57Var.getClass();
                return true;
            }
            xi3.k(jl9Var.a, it0.class, "Did not find image for %s in staging area");
            t57Var.getClass();
            try {
                return this.a.d(jl9Var);
            } catch (Exception unused) {
                return false;
            }
        }
    }

    public final zg6 c(jl9 jl9Var) throws IOException {
        String str = jl9Var.a;
        t57 t57Var = this.f;
        try {
            xi3.k(str, it0.class, "Disk cache read for %s");
            a aVarB = this.a.b(jl9Var);
            if (aVarB == null) {
                xi3.k(str, it0.class, "Disk cache miss for %s");
                t57Var.getClass();
                return null;
            }
            File file = aVarB.a;
            xi3.k(str, it0.class, "Found entry in disk cache for %s");
            t57Var.getClass();
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                ah6 ah6Var = this.b;
                int length = (int) file.length();
                ah6Var.getClass();
                bh6 bh6Var = new bh6((vg6) ah6Var.b, length);
                try {
                    ((m10) ah6Var.c).n(fileInputStream, bh6Var);
                    zg6 zg6VarH = bh6Var.h();
                    bh6Var.close();
                    fileInputStream.close();
                    xi3.k(str, it0.class, "Successful read from disk cache for %s");
                    return zg6VarH;
                } catch (Throwable th) {
                    bh6Var.close();
                    throw th;
                }
            } catch (Throwable th2) {
                fileInputStream.close();
                throw th2;
            }
        } catch (IOException e) {
            xi3.n(e, "Exception reading from cache for %s", str);
            t57Var.getClass();
            throw e;
        }
    }

    public final void d(jl9 jl9Var) {
        jl9Var.getClass();
        this.g.R(jl9Var);
        try {
            d8a.a(new ll(1, this, jl9Var), this.e);
        } catch (Exception e) {
            xi3.n(e, "Failed to schedule disk-cache remove for %s", jl9Var.a);
            d8a.b(e);
        }
    }

    public final void e(px0 px0Var, o83 o83Var) {
        xi3.k(px0Var.a(), it0.class, "About to write to disk-cache for key %s");
        try {
            this.a.f(px0Var, new j(13, o83Var, this));
            this.f.getClass();
            xi3.k(px0Var.a(), it0.class, "Successful disk-cache write for key %s");
        } catch (IOException e) {
            xi3.n(e, "Failed to write to disk-cache for key %s", px0Var.a());
        }
    }
}
