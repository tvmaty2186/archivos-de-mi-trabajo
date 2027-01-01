package defpackage;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.work.WorkInfo$State;
import androidx.work.impl.constraints.b;
import androidx.work.impl.constraints.c;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class wb4 implements k69, de7, vd3 {
    public static final String o = vy5.e("GreedyScheduler");
    public final Context a;
    public final xc2 c;
    public boolean d;
    public final w78 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final py5 f4476h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final tm1 f4477i;
    public Boolean k;
    public final b l;
    public final e8a m;
    public final pq n;
    public final HashMap b = new HashMap();
    public final Object e = new Object();
    public final py5 f = new py5(new vz8(1));
    public final HashMap j = new HashMap();

    public wb4(Context context, tm1 tm1Var, sha shaVar, w78 w78Var, py5 py5Var, e8a e8aVar) {
        this.a = context;
        aa4 aa4Var = tm1Var.g;
        this.c = new xc2(this, aa4Var, tm1Var.d);
        this.n = new pq(aa4Var, py5Var);
        this.m = e8aVar;
        this.l = new b(shaVar);
        this.f4477i = tm1Var;
        this.g = w78Var;
        this.f4476h = py5Var;
    }

    @Override // defpackage.k69
    public final void a(evb... evbVarArr) {
        long jMax;
        if (this.k == null) {
            this.k = Boolean.valueOf(u78.a(this.a, this.f4477i));
        }
        if (!this.k.booleanValue()) {
            vy5.c().d(o, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.d) {
            this.g.a(this);
            this.d = true;
        }
        HashSet<evb> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (evb evbVar : evbVarArr) {
            if (!this.f.e(jr0.k(evbVar))) {
                synchronized (this.e) {
                    try {
                        tub tubVarK = jr0.k(evbVar);
                        vb4 vb4Var = (vb4) this.j.get(tubVarK);
                        if (vb4Var == null) {
                            int i2 = evbVar.k;
                            this.f4477i.d.getClass();
                            vb4Var = new vb4(i2, System.currentTimeMillis());
                            this.j.put(tubVarK, vb4Var);
                        }
                        jMax = (((long) Math.max((evbVar.k - vb4Var.a) - 5, 0)) * 30000) + vb4Var.b;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                long jMax2 = Math.max(evbVar.a(), jMax);
                this.f4477i.d.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (evbVar.b == WorkInfo$State.ENQUEUED) {
                    if (jCurrentTimeMillis < jMax2) {
                        xc2 xc2Var = this.c;
                        if (xc2Var != null) {
                            aa4 aa4Var = xc2Var.b;
                            HashMap map = xc2Var.d;
                            Runnable runnable = (Runnable) map.remove(evbVar.a);
                            if (runnable != null) {
                                ((Handler) aa4Var.b).removeCallbacks(runnable);
                            }
                            s5 s5Var = new s5(14, xc2Var, evbVar);
                            map.put(evbVar.a, s5Var);
                            ((b4a) xc2Var.c).getClass();
                            ((Handler) aa4Var.b).postDelayed(s5Var, jMax2 - System.currentTimeMillis());
                        }
                    } else if (evbVar.i()) {
                        oo1 oo1Var = evbVar.j;
                        if (oo1Var.j()) {
                            vy5 vy5VarC = vy5.c();
                            evbVar.toString();
                            vy5VarC.getClass();
                        } else if (oo1Var.g()) {
                            vy5 vy5VarC2 = vy5.c();
                            evbVar.toString();
                            vy5VarC2.getClass();
                        } else {
                            hashSet.add(evbVar);
                            hashSet2.add(evbVar.a);
                        }
                    } else if (!this.f.e(jr0.k(evbVar))) {
                        vy5.c().getClass();
                        py5 py5Var = this.f;
                        py5Var.getClass();
                        mu9 mu9VarM = py5Var.M(jr0.k(evbVar));
                        this.n.i(mu9VarM);
                        py5 py5Var2 = this.f4476h;
                        py5Var2.getClass();
                        py5Var2.K(mu9VarM, null);
                    }
                }
            }
        }
        synchronized (this.e) {
            try {
                if (!hashSet.isEmpty()) {
                    TextUtils.join(",", hashSet2);
                    vy5.c().getClass();
                    for (evb evbVar2 : hashSet) {
                        tub tubVarK2 = jr0.k(evbVar2);
                        if (!this.b.containsKey(tubVarK2)) {
                            this.b.put(tubVarK2, c.a(this.l, evbVar2, ((vub) this.m).b, this));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.k69
    public final boolean b() {
        return false;
    }

    @Override // defpackage.vd3
    public final void c(tub tubVar, boolean z) {
        xh5 xh5Var;
        mu9 mu9VarI = this.f.I(tubVar);
        if (mu9VarI != null) {
            this.n.b(mu9VarI);
        }
        synchronized (this.e) {
            xh5Var = (xh5) this.b.remove(tubVar);
        }
        if (xh5Var != null) {
            vy5 vy5VarC = vy5.c();
            Objects.toString(tubVar);
            vy5VarC.getClass();
            xh5Var.h(null);
        }
        if (z) {
            return;
        }
        synchronized (this.e) {
            this.j.remove(tubVar);
        }
    }

    @Override // defpackage.k69
    public final void d(String str) {
        Runnable runnable;
        if (this.k == null) {
            this.k = Boolean.valueOf(u78.a(this.a, this.f4477i));
        }
        if (!this.k.booleanValue()) {
            vy5.c().d(o, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.d) {
            this.g.a(this);
            this.d = true;
        }
        vy5.c().getClass();
        xc2 xc2Var = this.c;
        if (xc2Var != null && (runnable = (Runnable) xc2Var.d.remove(str)) != null) {
            ((Handler) xc2Var.b.b).removeCallbacks(runnable);
        }
        for (mu9 mu9Var : this.f.J(str)) {
            this.n.b(mu9Var);
            py5 py5Var = this.f4476h;
            py5Var.getClass();
            py5Var.L(mu9Var, -512);
        }
    }

    @Override // defpackage.de7
    public final void e(evb evbVar, uo1 uo1Var) {
        tub tubVarK = jr0.k(evbVar);
        boolean z = uo1Var instanceof so1;
        py5 py5Var = this.f4476h;
        pq pqVar = this.n;
        py5 py5Var2 = this.f;
        if (z) {
            if (py5Var2.e(tubVarK)) {
                return;
            }
            vy5 vy5VarC = vy5.c();
            tubVarK.toString();
            vy5VarC.getClass();
            mu9 mu9VarM = py5Var2.M(tubVarK);
            pqVar.i(mu9VarM);
            py5Var.getClass();
            py5Var.K(mu9VarM, null);
            return;
        }
        vy5 vy5VarC2 = vy5.c();
        tubVarK.toString();
        vy5VarC2.getClass();
        mu9 mu9VarI = py5Var2.I(tubVarK);
        if (mu9VarI != null) {
            pqVar.b(mu9VarI);
            int iA = ((to1) uo1Var).a();
            py5Var.getClass();
            py5Var.L(mu9VarI, iA);
        }
    }
}
