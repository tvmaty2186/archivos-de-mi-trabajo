package com.bumptech.glide.load.engine;

import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import defpackage.a12;
import defpackage.eh7;
import defpackage.fw8;
import defpackage.gw5;
import defpackage.gw8;
import defpackage.gy5;
import defpackage.h93;
import defpackage.h94;
import defpackage.ho3;
import defpackage.i12;
import defpackage.i93;
import defpackage.ih7;
import defpackage.j12;
import defpackage.j8c;
import defpackage.k12;
import defpackage.k93;
import defpackage.l2c;
import defpackage.l38;
import defpackage.l93;
import defpackage.ll5;
import defpackage.m93;
import defpackage.mk3;
import defpackage.mna;
import defpackage.mq9;
import defpackage.mw8;
import defpackage.n93;
import defpackage.ov9;
import defpackage.p93;
import defpackage.pv2;
import defpackage.rx4;
import defpackage.sy5;
import defpackage.u12;
import defpackage.ux0;
import defpackage.v32;
import defpackage.vj3;
import defpackage.wz2;
import defpackage.x7c;
import defpackage.y20;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements j12, Runnable, Comparable, vj3 {
    public volatile k12 A;
    public volatile boolean B;
    public volatile boolean C;
    public boolean D;
    public final h93 d;
    public final l38 e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h94 f719h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ll5 f720i;
    public Priority j;
    public n93 k;
    public int l;
    public int m;
    public pv2 n;
    public ih7 o;
    public m93 p;
    public int q;
    public DecodeJob$Stage r;
    public DecodeJob$RunReason s;
    public Object t;
    public Thread u;
    public ll5 v;
    public ll5 w;
    public Object x;
    public DataSource y;
    public i12 z;
    public final v32 a = new v32();
    public final ArrayList b = new ArrayList();
    public final ov9 c = new ov9();
    public final mna f = new mna(18);
    public final y20 g = new y20();

    public b(h93 h93Var, i93 i93Var) {
        this.d = h93Var;
        this.e = i93Var;
    }

    public final fw8 a(i12 i12Var, Object obj, DataSource dataSource) {
        if (obj == null) {
            i12Var.b();
            return null;
        }
        try {
            int i2 = sy5.a;
            SystemClock.elapsedRealtimeNanos();
            fw8 fw8VarG = g(obj, dataSource);
            if (Log.isLoggable("DecodeJob", 2)) {
                fw8VarG.toString();
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(this.k);
                Thread.currentThread().getName();
            }
            return fw8VarG;
        } finally {
            i12Var.b();
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        b bVar = (b) obj;
        int iOrdinal = this.j.ordinal() - bVar.j.ordinal();
        return iOrdinal == 0 ? this.q - bVar.q : iOrdinal;
    }

    @Override // defpackage.j12
    public final void d(ll5 ll5Var, Object obj, i12 i12Var, DataSource dataSource, ll5 ll5Var2) {
        this.v = ll5Var;
        this.x = obj;
        this.z = i12Var;
        this.y = dataSource;
        this.w = ll5Var2;
        this.D = ll5Var != this.a.a().get(0);
        if (Thread.currentThread() == this.u) {
            h();
            return;
        }
        this.s = DecodeJob$RunReason.DECODE_DATA;
        m93 m93Var = this.p;
        (m93Var.m ? m93Var.f3626i : m93Var.f3625h).execute(this);
    }

    @Override // defpackage.j12
    public final void e(ll5 ll5Var, Exception exc, i12 i12Var, DataSource dataSource) {
        i12Var.b();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.setLoggingDetails(ll5Var, dataSource, i12Var.a());
        this.b.add(glideException);
        if (Thread.currentThread() == this.u) {
            m();
            return;
        }
        this.s = DecodeJob$RunReason.SWITCH_TO_SOURCE_SERVICE;
        m93 m93Var = this.p;
        (m93Var.m ? m93Var.f3626i : m93Var.f3625h).execute(this);
    }

    @Override // defpackage.vj3
    public final ov9 f() {
        return this.c;
    }

    public final fw8 g(Object obj, DataSource dataSource) {
        Class<?> cls = obj.getClass();
        v32 v32Var = this.a;
        gw5 gw5VarC = v32Var.c(cls);
        ih7 ih7Var = this.o;
        if (Build.VERSION.SDK_INT >= 26) {
            boolean z = dataSource == DataSource.RESOURCE_DISK_CACHE || v32Var.r;
            eh7 eh7Var = wz2.f4530i;
            Boolean bool = (Boolean) ih7Var.a(eh7Var);
            if (bool == null || (bool.booleanValue() && !z)) {
                ih7Var = new ih7();
                ux0 ux0Var = this.o.b;
                ux0 ux0Var2 = ih7Var.b;
                ux0Var2.h(ux0Var);
                ux0Var2.put(eh7Var, Boolean.valueOf(z));
            }
        }
        ih7 ih7Var2 = ih7Var;
        u12 u12VarG = this.f719h.a().g(obj);
        try {
            return gw5VarC.a(this.l, this.m, u12VarG, ih7Var2, new j8c(this, dataSource));
        } finally {
            u12VarG.b();
        }
    }

    public final void h() {
        fw8 fw8VarA;
        boolean zB;
        if (Log.isLoggable("DecodeJob", 2)) {
            String str = "data: " + this.x + ", cache key: " + this.v + ", fetcher: " + this.z;
            int i2 = sy5.a;
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(this.k);
            ", ".concat(str);
            Thread.currentThread().getName();
        }
        gy5 gy5Var = null;
        try {
            fw8VarA = a(this.z, this.x, this.y);
        } catch (GlideException e) {
            e.setLoggingDetails(this.w, this.y);
            this.b.add(e);
            fw8VarA = null;
        }
        if (fw8VarA == null) {
            m();
            return;
        }
        DataSource dataSource = this.y;
        if (fw8VarA instanceof rx4) {
            ((rx4) fw8VarA).initialize();
        }
        int i3 = 1;
        if (((gy5) this.f.d) != null) {
            gy5Var = (gy5) gy5.e.e();
            gy5Var.d = false;
            gy5Var.c = true;
            gy5Var.b = fw8VarA;
            fw8VarA = gy5Var;
        }
        o();
        m93 m93Var = this.p;
        synchronized (m93Var) {
            m93Var.n = fw8VarA;
            m93Var.o = dataSource;
        }
        synchronized (m93Var) {
            try {
                m93Var.b.a();
                if (m93Var.u) {
                    m93Var.n.recycle();
                    m93Var.e();
                } else {
                    if (((ArrayList) m93Var.a.b).isEmpty()) {
                        throw new IllegalStateException("Received a resource without any callbacks to notify");
                    }
                    if (m93Var.p) {
                        throw new IllegalStateException("Already have resource");
                    }
                    mk3 mk3Var = m93Var.e;
                    fw8 fw8Var = m93Var.n;
                    boolean z = m93Var.l;
                    n93 n93Var = m93Var.k;
                    c cVar = m93Var.c;
                    mk3Var.getClass();
                    m93Var.s = new p93(fw8Var, z, true, n93Var, cVar);
                    m93Var.p = true;
                    l93 l93Var = m93Var.a;
                    l93Var.getClass();
                    ArrayList arrayList = new ArrayList((ArrayList) l93Var.b);
                    m93Var.c(arrayList.size() + 1);
                    m93Var.f.c(m93Var, m93Var.k, m93Var.s);
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        k93 k93Var = (k93) obj;
                        k93Var.b.execute(new d(m93Var, k93Var.a, i3));
                    }
                    m93Var.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.r = DecodeJob$Stage.ENCODE;
        try {
            mna mnaVar = this.f;
            if (((gy5) mnaVar.d) != null) {
                try {
                    this.d.a().c((ll5) mnaVar.c, new mna((mw8) mnaVar.b, 17, (gy5) mnaVar.d, this.o));
                    ((gy5) mnaVar.d).b();
                } catch (Throwable th2) {
                    ((gy5) mnaVar.d).b();
                    throw th2;
                }
            }
            if (gy5Var != null) {
                gy5Var.b();
            }
            y20 y20Var = this.g;
            synchronized (y20Var) {
                y20Var.b = true;
                zB = y20Var.b();
            }
            if (zB) {
                l();
            }
        } catch (Throwable th3) {
            if (gy5Var == null) {
                throw th3;
            }
            gy5Var.b();
            throw th3;
        }
    }

    public final k12 i() {
        int i2 = a.b[this.r.ordinal()];
        v32 v32Var = this.a;
        if (i2 == 1) {
            return new gw8(v32Var, this);
        }
        if (i2 == 2) {
            return new a12(v32Var.a(), v32Var, this);
        }
        if (i2 == 3) {
            return new mq9(v32Var, this);
        }
        if (i2 == 4) {
            return null;
        }
        x7c.j(this.r, "Unrecognized stage: ");
        return null;
    }

    public final DecodeJob$Stage j(DecodeJob$Stage decodeJob$Stage) {
        boolean z;
        boolean z2;
        int i2 = a.b[decodeJob$Stage.ordinal()];
        if (i2 == 1) {
            switch (this.n.a) {
                case 0:
                case 2:
                    z = false;
                    break;
                case 1:
                default:
                    z = true;
                    break;
            }
            return z ? DecodeJob$Stage.DATA_CACHE : j(DecodeJob$Stage.DATA_CACHE);
        }
        if (i2 == 2) {
            return DecodeJob$Stage.SOURCE;
        }
        if (i2 == 3 || i2 == 4) {
            return DecodeJob$Stage.FINISHED;
        }
        if (i2 != 5) {
            ho3.g(decodeJob$Stage, "Unrecognized stage: ");
            return null;
        }
        switch (this.n.a) {
            case 0:
            case 1:
                z2 = false;
                break;
            case 2:
            default:
                z2 = true;
                break;
        }
        return z2 ? DecodeJob$Stage.RESOURCE_CACHE : j(DecodeJob$Stage.RESOURCE_CACHE);
    }

    public final void k() {
        boolean zB;
        o();
        GlideException glideException = new GlideException("Failed to load resource", new ArrayList(this.b));
        m93 m93Var = this.p;
        synchronized (m93Var) {
            m93Var.q = glideException;
        }
        synchronized (m93Var) {
            try {
                m93Var.b.a();
                if (m93Var.u) {
                    m93Var.e();
                } else {
                    if (((ArrayList) m93Var.a.b).isEmpty()) {
                        throw new IllegalStateException("Received an exception without any callbacks to notify");
                    }
                    if (m93Var.r) {
                        throw new IllegalStateException("Already failed once");
                    }
                    m93Var.r = true;
                    n93 n93Var = m93Var.k;
                    l93 l93Var = m93Var.a;
                    l93Var.getClass();
                    ArrayList arrayList = new ArrayList((ArrayList) l93Var.b);
                    m93Var.c(arrayList.size() + 1);
                    m93Var.f.c(m93Var, n93Var, null);
                    int size = arrayList.size();
                    int i2 = 0;
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        k93 k93Var = (k93) obj;
                        k93Var.b.execute(new d(m93Var, k93Var.a, i2));
                    }
                    m93Var.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        y20 y20Var = this.g;
        synchronized (y20Var) {
            y20Var.c = true;
            zB = y20Var.b();
        }
        if (zB) {
            l();
        }
    }

    public final void l() {
        y20 y20Var = this.g;
        synchronized (y20Var) {
            y20Var.b = false;
            y20Var.a = false;
            y20Var.c = false;
        }
        mna mnaVar = this.f;
        mnaVar.c = null;
        mnaVar.b = null;
        mnaVar.d = null;
        v32 v32Var = this.a;
        v32Var.c = null;
        v32Var.d = null;
        v32Var.n = null;
        v32Var.g = null;
        v32Var.k = null;
        v32Var.f4343i = null;
        v32Var.o = null;
        v32Var.j = null;
        v32Var.p = null;
        v32Var.a.clear();
        v32Var.l = false;
        v32Var.b.clear();
        v32Var.m = false;
        this.B = false;
        this.f719h = null;
        this.f720i = null;
        this.o = null;
        this.j = null;
        this.k = null;
        this.p = null;
        this.r = null;
        this.A = null;
        this.u = null;
        this.v = null;
        this.x = null;
        this.y = null;
        this.z = null;
        this.C = false;
        this.t = null;
        this.b.clear();
        this.e.d(this);
    }

    public final void m() {
        this.u = Thread.currentThread();
        int i2 = sy5.a;
        SystemClock.elapsedRealtimeNanos();
        boolean zA = false;
        while (!this.C && this.A != null && !(zA = this.A.a())) {
            this.r = j(this.r);
            this.A = i();
            if (this.r == DecodeJob$Stage.SOURCE) {
                this.s = DecodeJob$RunReason.SWITCH_TO_SOURCE_SERVICE;
                m93 m93Var = this.p;
                (m93Var.m ? m93Var.f3626i : m93Var.f3625h).execute(this);
                return;
            }
        }
        if ((this.r == DecodeJob$Stage.FINISHED || this.C) && !zA) {
            k();
        }
    }

    public final void n() {
        int i2 = a.a[this.s.ordinal()];
        if (i2 == 1) {
            this.r = j(DecodeJob$Stage.INITIALIZE);
            this.A = i();
            m();
        } else if (i2 == 2) {
            m();
        } else if (i2 == 3) {
            h();
        } else {
            x7c.j(this.s, "Unrecognized run reason: ");
        }
    }

    public final void o() {
        this.c.a();
        if (this.B) {
            l2c.q("Already notified", this.b.isEmpty() ? null : (Throwable) yz0.e(1, this.b));
        } else {
            this.B = true;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        i12 i12Var = this.z;
        try {
            try {
                if (this.C) {
                    k();
                    if (i12Var != null) {
                        i12Var.b();
                        return;
                    }
                    return;
                }
                n();
                if (i12Var != null) {
                    i12Var.b();
                }
            } catch (Throwable th) {
                if (i12Var != null) {
                    i12Var.b();
                }
                throw th;
            }
        } catch (CallbackException e) {
            throw e;
        } catch (Throwable th2) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Objects.toString(this.r);
            }
            if (this.r != DecodeJob$Stage.ENCODE) {
                this.b.add(th2);
                k();
            }
            if (!this.C) {
                throw th2;
            }
            throw th2;
        }
    }
}
