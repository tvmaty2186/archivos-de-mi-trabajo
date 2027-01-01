package com.bumptech.glide.request;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.c;
import defpackage.d94;
import defpackage.fw8;
import defpackage.h94;
import defpackage.hya;
import defpackage.i93;
import defpackage.ib9;
import defpackage.iv8;
import defpackage.j2b;
import defpackage.m93;
import defpackage.mq5;
import defpackage.nu8;
import defpackage.ov9;
import defpackage.q7a;
import defpackage.sy5;
import defpackage.wg0;
import defpackage.yu8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements nu8 {
    public static final boolean B = Log.isLoggable("GlideRequest", 2);
    public final RuntimeException A;
    public final ov9 a;
    public final Object b;
    public final iv8 c;
    public final yu8 d;
    public final Context e;
    public final h94 f;
    public final Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class f722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final wg0 f723i;
    public final int j;
    public final int k;
    public final Priority l;
    public final q7a m;
    public final List n;
    public final ib9 o;
    public final Executor p;
    public fw8 q;
    public i93 r;
    public volatile c s;
    public SingleRequest$Status t;
    public Drawable u;
    public Drawable v;
    public Drawable w;
    public int x;
    public int y;
    public boolean z;

    public a(Context context, h94 h94Var, Object obj, Object obj2, Class cls, wg0 wg0Var, int i2, int i3, Priority priority, q7a q7aVar, iv8 iv8Var, ArrayList arrayList, yu8 yu8Var, c cVar, ib9 ib9Var, Executor executor) {
        if (B) {
            String.valueOf(hashCode());
        }
        this.a = new ov9();
        this.b = obj;
        this.e = context;
        this.f = h94Var;
        this.g = obj2;
        this.f722h = cls;
        this.f723i = wg0Var;
        this.j = i2;
        this.k = i3;
        this.l = priority;
        this.m = q7aVar;
        this.c = iv8Var;
        this.n = arrayList;
        this.d = yu8Var;
        this.s = cVar;
        this.o = ib9Var;
        this.p = executor;
        this.t = SingleRequest$Status.PENDING;
        if (this.A == null && ((Map) h94Var.f2923h.b).containsKey(d94.class)) {
            this.A = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // defpackage.nu8
    public final boolean a() {
        boolean z;
        synchronized (this.b) {
            z = this.t == SingleRequest$Status.COMPLETE;
        }
        return z;
    }

    public final void b() {
        if (this.z) {
            j2b.h("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
            return;
        }
        this.a.a();
        this.m.a(this);
        i93 i93Var = this.r;
        if (i93Var != null) {
            synchronized (((c) i93Var.d)) {
                ((m93) i93Var.b).g((a) i93Var.c);
            }
            this.r = null;
        }
    }

    @Override // defpackage.nu8
    public final boolean c(nu8 nu8Var) {
        int i2;
        int i3;
        Object obj;
        Class cls;
        wg0 wg0Var;
        Priority priority;
        int size;
        int i4;
        int i5;
        Object obj2;
        Class cls2;
        wg0 wg0Var2;
        Priority priority2;
        int size2;
        boolean zEquals;
        if (!(nu8Var instanceof a)) {
            return false;
        }
        synchronized (this.b) {
            try {
                i2 = this.j;
                i3 = this.k;
                obj = this.g;
                cls = this.f722h;
                wg0Var = this.f723i;
                priority = this.l;
                List list = this.n;
                size = list != null ? list.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        a aVar = (a) nu8Var;
        synchronized (aVar.b) {
            try {
                i4 = aVar.j;
                i5 = aVar.k;
                obj2 = aVar.g;
                cls2 = aVar.f722h;
                wg0Var2 = aVar.f723i;
                priority2 = aVar.l;
                List list2 = aVar.n;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (i2 == i4 && i3 == i5) {
            if (obj == null) {
                zEquals = obj2 == null;
            } else {
                zEquals = obj.equals(obj2);
            }
            if (zEquals && cls.equals(cls2) && wg0Var.equals(wg0Var2) && priority == priority2 && size == size2) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.nu8
    public final void clear() {
        synchronized (this.b) {
            try {
                if (this.z) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.a.a();
                SingleRequest$Status singleRequest$Status = this.t;
                SingleRequest$Status singleRequest$Status2 = SingleRequest$Status.CLEARED;
                if (singleRequest$Status == singleRequest$Status2) {
                    return;
                }
                b();
                fw8 fw8Var = this.q;
                if (fw8Var != null) {
                    this.q = null;
                } else {
                    fw8Var = null;
                }
                yu8 yu8Var = this.d;
                if (yu8Var == null || yu8Var.b(this)) {
                    this.m.b(f());
                }
                this.t = singleRequest$Status2;
                if (fw8Var != null) {
                    this.s.getClass();
                    c.e(fw8Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.nu8
    public final boolean d() {
        boolean z;
        synchronized (this.b) {
            z = this.t == SingleRequest$Status.CLEARED;
        }
        return z;
    }

    @Override // defpackage.nu8
    public final boolean e() {
        boolean z;
        synchronized (this.b) {
            z = this.t == SingleRequest$Status.COMPLETE;
        }
        return z;
    }

    public final Drawable f() {
        if (this.v == null) {
            wg0 wg0Var = this.f723i;
            wg0Var.getClass();
            this.v = null;
            int i2 = wg0Var.e;
            if (i2 > 0) {
                this.v = g(i2);
            }
        }
        return this.v;
    }

    public final Drawable g(int i2) {
        this.f723i.getClass();
        Resources.Theme theme = this.e.getTheme();
        h94 h94Var = this.f;
        return mq5.y(h94Var, h94Var, i2, theme);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    public final void h(GlideException glideException, int i2) {
        boolean zH;
        boolean z;
        Drawable drawableF;
        this.a.a();
        synchronized (this.b) {
            try {
                glideException.setOrigin(this.A);
                int i3 = this.f.f2924i;
                if (i3 <= i2) {
                    Objects.toString(this.g);
                    if (i3 <= 4) {
                        glideException.logRootCauses("Glide");
                    }
                }
                this.r = null;
                this.t = SingleRequest$Status.FAILED;
                yu8 yu8Var = this.d;
                if (yu8Var != null) {
                    yu8Var.i(this);
                }
                boolean z2 = true;
                this.z = true;
                try {
                    List<iv8> list = this.n;
                    if (list != null) {
                        zH = false;
                        for (iv8 iv8Var : list) {
                            Object obj = this.g;
                            yu8 yu8Var2 = this.d;
                            if (yu8Var2 != null) {
                                yu8Var2.getRoot().a();
                            }
                            zH |= iv8Var.h(glideException, obj);
                        }
                    } else {
                        zH = false;
                    }
                    iv8 iv8Var2 = this.c;
                    if (iv8Var2 != null) {
                        Object obj2 = this.g;
                        yu8 yu8Var3 = this.d;
                        if (yu8Var3 != null) {
                            yu8Var3.getRoot().a();
                        }
                        if (iv8Var2.h(glideException, obj2)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (!(z | zH)) {
                        yu8 yu8Var4 = this.d;
                        if (yu8Var4 != null && !yu8Var4.f(this)) {
                            z2 = false;
                        }
                        if (z2) {
                            if (this.g == null) {
                                if (this.w == null) {
                                    this.f723i.getClass();
                                    this.w = null;
                                }
                                drawableF = this.w;
                            } else {
                                drawableF = null;
                            }
                            if (drawableF == null) {
                                if (this.u == null) {
                                    wg0 wg0Var = this.f723i;
                                    wg0Var.getClass();
                                    this.u = null;
                                    int i4 = wg0Var.d;
                                    if (i4 > 0) {
                                        this.u = g(i4);
                                    }
                                }
                                drawableF = this.u;
                            }
                            if (drawableF == null) {
                                drawableF = f();
                            }
                            this.m.i(drawableF);
                        }
                    }
                    this.z = false;
                } catch (Throwable th) {
                    this.z = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void i(fw8 fw8Var, DataSource dataSource) {
        this.a.a();
        fw8 fw8Var2 = null;
        try {
            synchronized (this.b) {
                try {
                    this.r = null;
                    if (fw8Var == null) {
                        h(new GlideException("Expected to receive a Resource<R> with an object of " + this.f722h + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = fw8Var.get();
                    try {
                        if (obj == null || !this.f722h.isAssignableFrom(obj.getClass())) {
                            this.q = null;
                            StringBuilder sb = new StringBuilder("Expected to receive an object of ");
                            sb.append(this.f722h);
                            sb.append(" but instead got ");
                            sb.append(obj != null ? obj.getClass() : "");
                            sb.append("{");
                            sb.append(obj);
                            sb.append("} inside Resource{");
                            sb.append(fw8Var);
                            sb.append("}.");
                            sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            h(new GlideException(sb.toString()), 5);
                        } else {
                            yu8 yu8Var = this.d;
                            if (yu8Var == null || yu8Var.h(this)) {
                                k(fw8Var, obj, dataSource);
                                return;
                            } else {
                                this.q = null;
                                this.t = SingleRequest$Status.COMPLETE;
                            }
                        }
                        this.s.getClass();
                        c.e(fw8Var);
                    } catch (Throwable th) {
                        fw8Var2 = fw8Var;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (fw8Var2 != null) {
                this.s.getClass();
                c.e(fw8Var2);
            }
            throw th3;
        }
    }

    @Override // defpackage.nu8
    public final boolean isRunning() {
        boolean z;
        synchronized (this.b) {
            try {
                SingleRequest$Status singleRequest$Status = this.t;
                z = singleRequest$Status == SingleRequest$Status.RUNNING || singleRequest$Status == SingleRequest$Status.WAITING_FOR_SIZE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.nu8
    public final void j() {
        synchronized (this.b) {
            try {
                if (this.z) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.a.a();
                int i2 = sy5.a;
                SystemClock.elapsedRealtimeNanos();
                if (this.g == null) {
                    if (hya.U(this.j, this.k)) {
                        this.x = this.j;
                        this.y = this.k;
                    }
                    if (this.w == null) {
                        this.f723i.getClass();
                        this.w = null;
                    }
                    h(new GlideException("Received null model"), this.w == null ? 5 : 3);
                    return;
                }
                SingleRequest$Status singleRequest$Status = this.t;
                if (singleRequest$Status == SingleRequest$Status.RUNNING) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (singleRequest$Status == SingleRequest$Status.COMPLETE) {
                    i(this.q, DataSource.MEMORY_CACHE);
                    return;
                }
                List<iv8> list = this.n;
                if (list != null) {
                    for (iv8 iv8Var : list) {
                    }
                }
                SingleRequest$Status singleRequest$Status2 = SingleRequest$Status.WAITING_FOR_SIZE;
                this.t = singleRequest$Status2;
                if (hya.U(this.j, this.k)) {
                    l(this.j, this.k);
                } else {
                    this.m.f(this);
                }
                SingleRequest$Status singleRequest$Status3 = this.t;
                if (singleRequest$Status3 == SingleRequest$Status.RUNNING || singleRequest$Status3 == singleRequest$Status2) {
                    yu8 yu8Var = this.d;
                    if (yu8Var == null || yu8Var.f(this)) {
                        this.m.g(f());
                    }
                }
                if (B) {
                    SystemClock.elapsedRealtimeNanos();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(fw8 fw8Var, Object obj, DataSource dataSource) {
        boolean zC;
        yu8 yu8Var = this.d;
        if (yu8Var != null) {
            yu8Var.getRoot().a();
        }
        this.t = SingleRequest$Status.COMPLETE;
        this.q = fw8Var;
        int i2 = this.f.f2924i;
        Object obj2 = this.g;
        if (i2 <= 3) {
            Objects.toString(dataSource);
            Objects.toString(obj2);
            int i3 = sy5.a;
            SystemClock.elapsedRealtimeNanos();
        }
        if (yu8Var != null) {
            yu8Var.g(this);
        }
        boolean z = true;
        this.z = true;
        try {
            List list = this.n;
            if (list != null) {
                Iterator it = list.iterator();
                zC = false;
                while (it.hasNext()) {
                    zC |= ((iv8) it.next()).c(obj, obj2);
                }
            } else {
                zC = false;
            }
            iv8 iv8Var = this.c;
            if (iv8Var == null || !iv8Var.c(obj, obj2)) {
                z = false;
            }
            if (!(z | zC)) {
                this.o.getClass();
                this.m.e(obj);
            }
        } finally {
            this.z = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    public final void l(int i2, int i3) throws Throwable {
        ?? r1;
        int i4 = i2;
        this.a.a();
        Object obj = this.b;
        synchronized (obj) {
            try {
                try {
                    boolean z = B;
                    if (z) {
                        int i5 = sy5.a;
                        SystemClock.elapsedRealtimeNanos();
                    }
                    if (this.t != SingleRequest$Status.WAITING_FOR_SIZE) {
                        return;
                    }
                    SingleRequest$Status singleRequest$Status = SingleRequest$Status.RUNNING;
                    this.t = singleRequest$Status;
                    this.f723i.getClass();
                    this.x = i4 == Integer.MIN_VALUE ? i4 : Math.round(i4 * 1.0f);
                    this.y = i3 == Integer.MIN_VALUE ? i3 : Math.round(1.0f * i3);
                    if (z) {
                        int i6 = sy5.a;
                        SystemClock.elapsedRealtimeNanos();
                    }
                    c cVar = this.s;
                    h94 h94Var = this.f;
                    Object obj2 = this.g;
                    wg0 wg0Var = this.f723i;
                    this.r = cVar.a(h94Var, obj2, wg0Var.f4490i, this.x, this.y, wg0Var.n, this.f722h, this.l, wg0Var.b, wg0Var.m, wg0Var.j, wg0Var.q, wg0Var.l, wg0Var.f, wg0Var.r, this, this.p);
                    if (this.t != singleRequest$Status) {
                        this.r = null;
                    }
                    if (z) {
                        int i7 = sy5.a;
                        SystemClock.elapsedRealtimeNanos();
                    }
                } catch (Throwable th) {
                    th = th;
                    r1 = obj;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                r1 = i4;
            }
        }
    }

    @Override // defpackage.nu8
    public final void pause() {
        synchronized (this.b) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        Object obj;
        Class cls;
        synchronized (this.b) {
            obj = this.g;
            cls = this.f722h;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
