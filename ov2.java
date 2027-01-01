package defpackage;

import android.os.SystemClock;
import bolts.ExecutorException;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.imagepipeline.producers.DiskCacheDecision$DiskCacheDecisionNoDiskCacheChosenException;
import com.facebook.imagepipeline.request.ImageRequest$RequestLevel;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.BuildConfig;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ov2 implements a88 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ov2(a88 a88Var, pz pzVar, ExecutorService executorService) {
        this.a = 4;
        a88Var.getClass();
        this.b = a88Var;
        this.c = pzVar;
        executorService.getClass();
        this.d = executorService;
    }

    public static Map c(d88 d88Var, og0 og0Var, boolean z, int i2) {
        if (d88Var.i(og0Var, "DiskCacheProducer")) {
            return z ? ImmutableMap.of("cached_value_found", String.valueOf(z), "encodedImageSize", String.valueOf(i2)) : ImmutableMap.of("cached_value_found", String.valueOf(z));
        }
        return null;
    }

    public static void g(bh6 bh6Var, int i2, dw0 dw0Var, jd0 jd0Var) throws Throwable {
        u62 u62VarY = u62.Y(bh6Var.h());
        o83 o83Var = null;
        try {
            o83 o83Var2 = new o83(u62VarY);
            try {
                o83Var2.f3784i = dw0Var;
                o83Var2.r();
                jd0Var.g(i2, o83Var2);
                o83Var2.close();
                u62VarY.close();
            } catch (Throwable th) {
                th = th;
                o83Var = o83Var2;
                o83.b(o83Var);
                u62.p(u62VarY);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.a88
    public final void b(jd0 jd0Var, og0 og0Var) {
        d8a d8aVarB;
        boolean z;
        boolean z2 = false;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                ut4 ut4Var = og0Var.a;
                d88 d88Var = og0Var.c;
                if (!ut4Var.c(16)) {
                    f(jd0Var, og0Var);
                    return;
                }
                d88Var.a(og0Var, "DiskCacheProducer");
                ((s62) this.c).getClass();
                jl9 jl9VarW = s62.w(ut4Var.b);
                uv2 uv2Var = (uv2) ((l2a) this.b).get();
                it0 it0VarI = c94.i(ut4Var, uv2Var.c(), uv2Var.b(), uv2Var.a());
                if (it0VarI == null) {
                    d88Var.b(og0Var, "DiskCacheProducer", new DiskCacheDecision$DiskCacheDecisionNoDiskCacheChosenException("Got no disk cache for CacheChoice: " + Integer.valueOf(ut4Var.a.ordinal()).toString()), null);
                    f(jd0Var, og0Var);
                    return;
                }
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                String str = jl9VarW.a;
                w34.y();
                o83 o83VarO = it0VarI.g.O(jl9VarW);
                if (o83VarO == null) {
                    try {
                        d8aVarB = d8a.a(new gt0(atomicBoolean, objArr == true ? 1 : 0, it0VarI, jl9VarW), it0VarI.d);
                    } catch (Exception e) {
                        xi3.n(e, "Failed to schedule disk-cache read for %s", str);
                        d8aVarB = d8a.b(e);
                    }
                    break;
                } else {
                    xi3.k(str, it0.class, "Found image for %s in staging area");
                    it0VarI.f.getClass();
                    d8aVarB = new d8a();
                    if (!d8aVarB.g(o83VarO)) {
                        j2b.h("Cannot set the result of a completed task.");
                        return;
                    }
                }
                nv2 nv2Var = new nv2(this, d88Var, og0Var, jd0Var);
                d8aVarB.getClass();
                qo0 qo0Var = d8a.f2599h;
                iy4 iy4Var = new iy4(25);
                synchronized (d8aVarB.a) {
                    try {
                        synchronized (d8aVarB.a) {
                            z = d8aVarB.b;
                            break;
                        }
                        if (!z) {
                            d8aVarB.f.add(new x7a(iy4Var, nv2Var, qo0Var));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    try {
                        qo0Var.execute(new ky0(iy4Var, 13, nv2Var, d8aVarB));
                    } catch (Exception e2) {
                        iy4Var.h0(new ExecutorException(e2));
                    }
                    break;
                }
                og0Var.a(new a42(atomicBoolean, 1));
                return;
            case 1:
                if (og0Var.e.getValue() < ImageRequest$RequestLevel.DISK_CACHE.getValue()) {
                    ((a88) this.d).b(og0Var.a.c(32) ? new rv2(jd0Var, og0Var, (l2a) this.b, (s62) this.c) : jd0Var, og0Var);
                    return;
                } else {
                    og0Var.j("disk", "nil-result_write");
                    jd0Var.g(1, null);
                    return;
                }
            case 2:
                og0Var.c.a(og0Var, "NetworkFetchProducer");
                sa2 sa2Var = (sa2) this.d;
                pk3 pk3VarM = sa2Var.m(jd0Var, og0Var);
                sa2Var.s(pk3VarM, new ee6(this, 7, pk3VarM, z2));
                return;
            case 3:
                qg6 qg6Var = (qg6) this.b;
                ov2 ov2Var = (ov2) this.d;
                d88 d88Var2 = og0Var.c;
                ut4 ut4Var2 = og0Var.a;
                Object obj = og0Var.d;
                c48 c48Var = ut4Var2.p;
                if (c48Var == null || c48Var.b() == null) {
                    ov2Var.b(jd0Var, og0Var);
                    return;
                }
                d88Var2.a(og0Var, "PostprocessedBitmapMemoryCacheProducer");
                ((s62) this.c).getClass();
                gn0 gn0VarZ = s62.z(ut4Var2, obj);
                u62 u62Var = ut4Var2.c(1) ? qg6Var.get(gn0VarZ) : null;
                if (u62Var == null) {
                    in0 in0Var = new in0(jd0Var, gn0VarZ, qg6Var, ut4Var2.c(2));
                    d88Var2.c(og0Var, "PostprocessedBitmapMemoryCacheProducer", d88Var2.i(og0Var, "PostprocessedBitmapMemoryCacheProducer") ? ImmutableMap.of("cached_value_found", TJAdUnitConstants.String.FALSE) : null);
                    ov2Var.b(in0Var, og0Var);
                    return;
                } else {
                    d88Var2.c(og0Var, "PostprocessedBitmapMemoryCacheProducer", d88Var2.i(og0Var, "PostprocessedBitmapMemoryCacheProducer") ? ImmutableMap.of("cached_value_found", "true") : null);
                    d88Var2.d(og0Var, "PostprocessedBitmapMemoryCacheProducer", true);
                    og0Var.j("memory_bitmap", "postprocessed");
                    jd0Var.i(1.0f);
                    jd0Var.g(1, u62Var);
                    u62Var.close();
                    return;
                }
            default:
                d88 d88Var3 = og0Var.c;
                c48 c48Var2 = og0Var.a.p;
                c48Var2.getClass();
                ((a88) this.b).b(new dg(new d48(this, jd0Var, d88Var3, c48Var2, og0Var), 1), og0Var);
                return;
        }
    }

    public void d(bh6 bh6Var, pk3 pk3Var) throws Throwable {
        int i2 = bh6Var.c;
        og0 og0Var = pk3Var.b;
        Map mapX = !og0Var.c.i(og0Var, "NetworkFetchProducer") ? null : ((sa2) this.d).x(pk3Var, i2);
        d88 d88Var = og0Var.c;
        d88Var.c(og0Var, "NetworkFetchProducer", mapX);
        d88Var.d(og0Var, "NetworkFetchProducer", true);
        og0Var.j("network", BuildConfig.FLAVOR);
        g(bh6Var, 1 | pk3Var.d, pk3Var.e, pk3Var.a);
    }

    public void e(bh6 bh6Var, pk3 pk3Var) throws Throwable {
        og0 og0Var = pk3Var.b;
        if (og0Var.l.n == null || !og0Var.f()) {
            return;
        }
        ((sa2) this.d).getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - pk3Var.c >= 100) {
            pk3Var.c = jUptimeMillis;
            og0Var.c.f(og0Var);
            g(bh6Var, pk3Var.d, pk3Var.e, pk3Var.a);
        }
    }

    public void f(jd0 jd0Var, og0 og0Var) {
        if (og0Var.e.getValue() < ImageRequest$RequestLevel.DISK_CACHE.getValue()) {
            ((ov2) this.d).b(jd0Var, og0Var);
        } else {
            og0Var.j("disk", "nil-result_read");
            jd0Var.g(1, null);
        }
    }

    public /* synthetic */ ov2(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
