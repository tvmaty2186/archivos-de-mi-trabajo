package com.bumptech.glide.load.engine;

import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import defpackage.c36;
import defpackage.d6;
import defpackage.e61;
import defpackage.eg0;
import defpackage.fw8;
import defpackage.g36;
import defpackage.h93;
import defpackage.h94;
import defpackage.i93;
import defpackage.ih7;
import defpackage.ju1;
import defpackage.k05;
import defpackage.kfa;
import defpackage.l94;
import defpackage.ll5;
import defpackage.m93;
import defpackage.n93;
import defpackage.p93;
import defpackage.pv2;
import defpackage.sy5;
import defpackage.ux0;
import defpackage.v12;
import defpackage.v32;
import defpackage.ve9;
import defpackage.wj1;
import defpackage.wt9;
import defpackage.zg0;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f721h = Log.isLoggable("Engine", 2);
    public final v12 a;
    public final k05 b;
    public final g36 c;
    public final kfa d;
    public final eg0 e;
    public final wj1 f;
    public final ve9 g;

    public c(g36 g36Var, e61 e61Var, l94 l94Var, l94 l94Var2, l94 l94Var3, l94 l94Var4) {
        this.c = g36Var;
        h93 h93Var = new h93(e61Var);
        ve9 ve9Var = new ve9(3);
        this.g = ve9Var;
        synchronized (this) {
            synchronized (ve9Var) {
                ve9Var.e = this;
            }
        }
        this.b = new k05(10);
        this.a = new v12(1);
        kfa kfaVar = new kfa();
        kfaVar.g = ju1.a0(150, new wt9(kfaVar, 21));
        kfaVar.a = l94Var;
        kfaVar.b = l94Var2;
        kfaVar.c = l94Var3;
        kfaVar.d = l94Var4;
        kfaVar.e = this;
        kfaVar.f = this;
        this.d = kfaVar;
        this.f = new wj1(h93Var);
        this.e = new eg0(11);
        g36Var.d = this;
    }

    public static void e(fw8 fw8Var) {
        if (fw8Var instanceof p93) {
            ((p93) fw8Var).c();
        } else {
            zg0.p("Cannot release anything but an EngineResource");
        }
    }

    public final i93 a(h94 h94Var, Object obj, ll5 ll5Var, int i2, int i3, Class cls, Class cls2, Priority priority, pv2 pv2Var, ux0 ux0Var, boolean z, boolean z2, ih7 ih7Var, boolean z3, boolean z4, com.bumptech.glide.request.a aVar, Executor executor) {
        long jElapsedRealtimeNanos;
        if (f721h) {
            int i4 = sy5.a;
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        } else {
            jElapsedRealtimeNanos = 0;
        }
        this.b.getClass();
        n93 n93Var = new n93(obj, ll5Var, i2, i3, ux0Var, cls, cls2, ih7Var);
        synchronized (this) {
            try {
                p93 p93VarB = b(n93Var, z3, jElapsedRealtimeNanos);
                if (p93VarB == null) {
                    return f(h94Var, obj, ll5Var, i2, i3, cls, cls2, priority, pv2Var, ux0Var, z, z2, ih7Var, z3, z4, aVar, executor, n93Var, jElapsedRealtimeNanos);
                }
                aVar.i(p93VarB, DataSource.MEMORY_CACHE);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final p93 b(n93 n93Var, boolean z, long j) {
        p93 p93Var;
        Object obj;
        c cVar;
        n93 n93Var2;
        p93 p93Var2;
        if (z) {
            ve9 ve9Var = this.g;
            synchronized (ve9Var) {
                d6 d6Var = (d6) ((HashMap) ve9Var.c).get(n93Var);
                if (d6Var == null) {
                    p93Var = null;
                } else {
                    p93Var = (p93) d6Var.get();
                    if (p93Var == null) {
                        ve9Var.x(d6Var);
                    }
                }
            }
            if (p93Var != null) {
                p93Var.b();
            }
            if (p93Var != null) {
                if (f721h) {
                    int i2 = sy5.a;
                    SystemClock.elapsedRealtimeNanos();
                    Objects.toString(n93Var);
                }
                return p93Var;
            }
            g36 g36Var = this.c;
            synchronized (g36Var) {
                c36 c36Var = (c36) ((LinkedHashMap) g36Var.c).remove(n93Var);
                if (c36Var == null) {
                    obj = null;
                } else {
                    g36Var.b -= (long) c36Var.b;
                    obj = c36Var.a;
                }
            }
            fw8 fw8Var = (fw8) obj;
            if (fw8Var == null) {
                cVar = this;
                n93Var2 = n93Var;
                p93Var2 = null;
            } else if (fw8Var instanceof p93) {
                p93Var2 = (p93) fw8Var;
                cVar = this;
                n93Var2 = n93Var;
            } else {
                cVar = this;
                n93Var2 = n93Var;
                p93Var2 = new p93(fw8Var, true, true, n93Var2, cVar);
            }
            if (p93Var2 != null) {
                p93Var2.b();
                cVar.g.b(n93Var2, p93Var2);
            }
            if (p93Var2 != null) {
                if (f721h) {
                    int i3 = sy5.a;
                    SystemClock.elapsedRealtimeNanos();
                    Objects.toString(n93Var2);
                }
                return p93Var2;
            }
        }
        return null;
    }

    public final synchronized void c(m93 m93Var, n93 n93Var, p93 p93Var) {
        if (p93Var != null) {
            try {
                if (p93Var.a) {
                    this.g.b(n93Var, p93Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        v12 v12Var = this.a;
        v12Var.getClass();
        m93Var.getClass();
        HashMap map = v12Var.a;
        if (m93Var == map.get(n93Var)) {
            map.remove(n93Var);
        }
    }

    public final void d(ll5 ll5Var, p93 p93Var) {
        ve9 ve9Var = this.g;
        synchronized (ve9Var) {
            d6 d6Var = (d6) ((HashMap) ve9Var.c).remove(ll5Var);
            if (d6Var != null) {
                d6Var.c = null;
                d6Var.clear();
            }
        }
        if (p93Var.a) {
        } else {
            this.e.y(p93Var, false);
        }
    }

    public final i93 f(h94 h94Var, Object obj, ll5 ll5Var, int i2, int i3, Class cls, Class cls2, Priority priority, pv2 pv2Var, Map map, boolean z, boolean z2, ih7 ih7Var, boolean z3, boolean z4, com.bumptech.glide.request.a aVar, Executor executor, n93 n93Var, long j) {
        l94 l94Var;
        m93 m93Var = (m93) this.a.a.get(n93Var);
        if (m93Var != null) {
            m93Var.a(aVar, executor);
            if (f721h) {
                int i4 = sy5.a;
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(n93Var);
            }
            return new i93(this, aVar, m93Var);
        }
        m93 m93Var2 = (m93) ((i93) this.d.g).e();
        synchronized (m93Var2) {
            m93Var2.k = n93Var;
            m93Var2.l = z3;
            m93Var2.m = z4;
        }
        wj1 wj1Var = this.f;
        b bVar = (b) ((i93) wj1Var.d).e();
        int i5 = wj1Var.b;
        wj1Var.b = i5 + 1;
        v32 v32Var = bVar.a;
        h93 h93Var = bVar.d;
        v32Var.c = h94Var;
        v32Var.d = obj;
        v32Var.n = ll5Var;
        v32Var.e = i2;
        v32Var.f = i3;
        v32Var.p = pv2Var;
        v32Var.g = cls;
        v32Var.f4342h = h93Var;
        v32Var.k = cls2;
        v32Var.o = priority;
        v32Var.f4343i = ih7Var;
        v32Var.j = map;
        v32Var.q = z;
        v32Var.r = z2;
        bVar.f719h = h94Var;
        bVar.f720i = ll5Var;
        bVar.j = priority;
        bVar.k = n93Var;
        bVar.l = i2;
        bVar.m = i3;
        bVar.n = pv2Var;
        bVar.o = ih7Var;
        bVar.p = m93Var2;
        bVar.q = i5;
        bVar.s = DecodeJob$RunReason.INITIALIZE;
        bVar.t = obj;
        v12 v12Var = this.a;
        v12Var.getClass();
        v12Var.a.put(n93Var, m93Var2);
        m93Var2.a(aVar, executor);
        synchronized (m93Var2) {
            m93Var2.t = bVar;
            DecodeJob$Stage decodeJob$StageJ = bVar.j(DecodeJob$Stage.INITIALIZE);
            if (decodeJob$StageJ == DecodeJob$Stage.RESOURCE_CACHE || decodeJob$StageJ == DecodeJob$Stage.DATA_CACHE) {
                l94Var = m93Var2.g;
            } else {
                l94Var = m93Var2.m ? m93Var2.f3626i : m93Var2.f3625h;
            }
            l94Var.execute(bVar);
        }
        if (f721h) {
            int i6 = sy5.a;
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(n93Var);
        }
        return new i93(this, aVar, m93Var2);
    }
}
