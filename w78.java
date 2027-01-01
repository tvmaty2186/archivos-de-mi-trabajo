package defpackage;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class w78 {
    public static final String l = vy5.e("Processor");
    public final Context b;
    public final tm1 c;
    public final vub d;
    public final WorkDatabase e;
    public final HashMap g = new HashMap();
    public final HashMap f = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashSet f4464i = new HashSet();
    public final ArrayList j = new ArrayList();
    public PowerManager.WakeLock a = null;
    public final Object k = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f4463h = new HashMap();

    public w78(Context context, tm1 tm1Var, vub vubVar, WorkDatabase workDatabase) {
        this.b = context;
        this.c = tm1Var;
        this.d = vubVar;
        this.e = workDatabase;
    }

    public static boolean d(d dVar, int i2) {
        if (dVar == null) {
            vy5.c().getClass();
            return false;
        }
        dVar.b(i2);
        vy5.c().getClass();
        return true;
    }

    public final void a(vd3 vd3Var) {
        synchronized (this.k) {
            this.j.add(vd3Var);
        }
    }

    public final d b(String str) {
        d dVar = (d) this.f.remove(str);
        boolean z = dVar != null;
        if (!z) {
            dVar = (d) this.g.remove(str);
        }
        this.f4463h.remove(str);
        if (z) {
            synchronized (this.k) {
                try {
                    if (this.f.isEmpty()) {
                        try {
                            this.b.startService(j5a.b(this.b));
                        } catch (Throwable th) {
                            vy5.c().b(l, "Unable to stop foreground service", th);
                        }
                        PowerManager.WakeLock wakeLock = this.a;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.a = null;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return dVar;
    }

    public final d c(String str) {
        d dVar = (d) this.f.get(str);
        return dVar == null ? (d) this.g.get(str) : dVar;
    }

    public final boolean e(String str) {
        boolean z;
        synchronized (this.k) {
            z = c(str) != null;
        }
        return z;
    }

    public final void f(vd3 vd3Var) {
        synchronized (this.k) {
            this.j.remove(vd3Var);
        }
    }

    public final void g(tub tubVar) {
        this.d.d.execute(new fr7(9, this, tubVar));
    }

    public final boolean h(mu9 mu9Var, rl7 rl7Var) {
        tub tubVarA = mu9Var.a();
        String strB = tubVarA.b();
        ArrayList arrayList = new ArrayList();
        evb evbVar = (evb) this.e.runInTransaction(new gt0(this, 2, arrayList, strB));
        if (evbVar == null) {
            vy5 vy5VarC = vy5.c();
            tubVarA.toString();
            vy5VarC.getClass();
            g(tubVarA);
            return false;
        }
        synchronized (this.k) {
            try {
                if (e(strB)) {
                    Set set = (Set) this.f4463h.get(strB);
                    if (((mu9) set.iterator().next()).a().a() == tubVarA.a()) {
                        set.add(mu9Var);
                        vy5 vy5VarC2 = vy5.c();
                        tubVarA.toString();
                        vy5VarC2.getClass();
                    } else {
                        g(tubVarA);
                    }
                    return false;
                }
                if (evbVar.c() != tubVarA.a()) {
                    g(tubVarA);
                    return false;
                }
                dy0 dy0Var = new dy0(this.b, this.c, this.d, this, this.e, evbVar, arrayList);
                dy0Var.e(rl7Var);
                d dVarA = dy0Var.a();
                ry0 ry0VarC = dVarA.c();
                ry0VarC.b.addListener(new bw4(this, 20, ry0VarC, dVarA), this.d.d);
                this.g.put(strB, dVarA);
                HashSet hashSet = new HashSet();
                hashSet.add(mu9Var);
                this.f4463h.put(strB, hashSet);
                vy5 vy5VarC3 = vy5.c();
                tubVarA.toString();
                vy5VarC3.getClass();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
