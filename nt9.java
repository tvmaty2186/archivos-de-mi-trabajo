package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class nt9 implements zp {
    public final zs a;
    public final of9 b;
    public final us c;
    public final yg6 d;
    public final mq e;
    public volatile boolean f;
    public volatile boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public vq f3754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3755i;
    public int j;
    public ScheduledFuture k;
    public final AtomicBoolean l = new AtomicBoolean(false);
    public final lt9 m = new lt9(this, 2);
    public final mt9 n;
    public final mt9 o;

    /* JADX WARN: Type inference failed for: r1v3, types: [mt9] */
    /* JADX WARN: Type inference failed for: r1v4, types: [mt9] */
    public nt9(zs zsVar, of9 of9Var, us usVar, yg6 yg6Var, mq mqVar) {
        this.a = zsVar;
        this.b = of9Var;
        this.c = usVar;
        this.d = yg6Var;
        this.e = mqVar;
        final int i2 = 0;
        this.n = new Function1(this) { // from class: mt9
            public final /* synthetic */ nt9 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                nt9 nt9Var = this.b;
                switch (i3) {
                    case 0:
                        as5 as5Var = (as5) obj;
                        as5Var.getClass();
                        yg6 yg6Var2 = nt9Var.d;
                        boolean z = as5Var.a;
                        synchronized (yg6Var2) {
                            if (yg6Var2.g != z) {
                                yg6Var2.g = z;
                                yg6Var2.d();
                            }
                        }
                        nt9Var.g(new vr9(3, nt9Var, as5Var));
                        return Unit.a;
                    default:
                        xg6 xg6Var = (xg6) obj;
                        xg6Var.getClass();
                        nt9Var.g(new vr9(2, nt9Var, xg6Var));
                        return Unit.a;
                }
            }
        };
        final int i3 = 1;
        this.o = new Function1(this) { // from class: mt9
            public final /* synthetic */ nt9 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                nt9 nt9Var = this.b;
                switch (i4) {
                    case 0:
                        as5 as5Var = (as5) obj;
                        as5Var.getClass();
                        yg6 yg6Var2 = nt9Var.d;
                        boolean z = as5Var.a;
                        synchronized (yg6Var2) {
                            if (yg6Var2.g != z) {
                                yg6Var2.g = z;
                                yg6Var2.d();
                            }
                        }
                        nt9Var.g(new vr9(3, nt9Var, as5Var));
                        return Unit.a;
                    default:
                        xg6 xg6Var = (xg6) obj;
                        xg6Var.getClass();
                        nt9Var.g(new vr9(2, nt9Var, xg6Var));
                        return Unit.a;
                }
            }
        };
    }

    @Override // defpackage.zp
    public final boolean a(iq iqVar) {
        iqVar.getClass();
        return true;
    }

    @Override // defpackage.zp
    public final void b(vq vqVar) {
        this.f3754h = vqVar;
        mt9 mt9Var = this.o;
        mt9Var.getClass();
        this.d.f4630i.addIfAbsent(mt9Var);
        vqVar.l.a(this.n);
        wr wrVar = wr.a;
        lt9 lt9Var = this.m;
        lt9Var.getClass();
        wr.c.addIfAbsent(lt9Var);
        g(new lt9(this, 1));
    }

    @Override // defpackage.zp
    public final void close() {
        this.g = true;
        ScheduledFuture scheduledFuture = this.k;
        int i2 = 0;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        vq vqVar = this.f3754h;
        if (vqVar == null) {
            Intrinsics.h("context");
            throw null;
        }
        vqVar.l.b(this.n);
        wr wrVar = wr.a;
        lt9 lt9Var = this.m;
        lt9Var.getClass();
        wr.c.remove(lt9Var);
        yg6 yg6Var = this.d;
        mt9 mt9Var = this.o;
        mt9Var.getClass();
        yg6Var.f4630i.remove(mt9Var);
        this.d.close();
        if (this.f3754h != null) {
            kr.b().execute(new kt9(this, i2));
        } else {
            Intrinsics.h("context");
            throw null;
        }
    }

    public final void e() {
        if (this.f || this.g || this.f3755i >= 3) {
            return;
        }
        try {
            this.b.c();
            if (this.g) {
                return;
            }
            this.f = true;
            yg6 yg6Var = this.d;
            synchronized (yg6Var) {
                try {
                    if (!yg6Var.f && !yg6Var.e) {
                        yg6Var.e = true;
                        yg6Var.a.registerComponentCallbacks(yg6Var);
                        yg6Var.d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            yg6 yg6Var2 = this.d;
            vq vqVar = this.f3754h;
            if (vqVar == null) {
                Intrinsics.h("context");
                throw null;
            }
            boolean z = vqVar.l.g.a;
            synchronized (yg6Var2) {
                if (yg6Var2.g != z) {
                    yg6Var2.g = z;
                    yg6Var2.d();
                }
            }
            this.e.invoke();
        } catch (Throwable th2) {
            Iterator it = a.m(tb9.d(th2, new it8(19)), 8).iterator();
            while (it.hasNext()) {
                if (((Throwable) it.next()) instanceof IOException) {
                    int i2 = this.j + 1;
                    if (i2 > 7) {
                        i2 = 7;
                    }
                    this.j = i2;
                    return;
                }
            }
            this.f3755i++;
        }
    }

    public final void f() {
        int i2;
        ScheduledFuture scheduledFuture = this.k;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.k = null;
        if (this.g) {
            return;
        }
        if (this.f || this.f3755i < 3) {
            vq vqVar = this.f3754h;
            if (vqVar == null) {
                Intrinsics.h("context");
                throw null;
            }
            if (vqVar.l.g.a) {
                boolean z = this.f;
                int i3 = 1;
                long j = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
                if (!z && (i2 = this.j) > 0) {
                    j = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS << (i2 - 1);
                    if (j > 300000) {
                        j = 300000;
                    }
                } else if (this.f) {
                    j = 30000;
                }
                if (this.f3754h != null) {
                    this.k = kr.b().schedule(new kt9(this, i3), j, TimeUnit.MILLISECONDS);
                } else {
                    Intrinsics.h("context");
                    throw null;
                }
            }
        }
    }

    public final void g(Function0 function0) {
        if (this.g) {
            return;
        }
        if (this.f3754h != null) {
            kr.b().execute(new fr7(28, this, function0));
        } else {
            Intrinsics.h("context");
            throw null;
        }
    }

    @Override // defpackage.zp
    public final void c() {
    }

    @Override // defpackage.zp
    public final void d(boolean z) {
    }
}
