package com.vungle.ads.internal.network;

import defpackage.bt0;
import defpackage.ex8;
import defpackage.fx8;
import defpackage.fy0;
import defpackage.jx8;
import defpackage.kx8;
import defpackage.l8c;
import defpackage.px8;
import defpackage.y02;
import java.io.IOException;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m {
    public final fy0 a;
    public final com.vungle.ads.internal.network.converters.a b;

    static {
        new h();
    }

    public m(fy0 fy0Var, com.vungle.ads.internal.network.converters.a aVar) {
        fy0Var.getClass();
        aVar.getClass();
        this.a = fy0Var;
        this.b = aVar;
    }

    public final o a(fx8 fx8Var) throws IOException {
        kx8 kx8Var = fx8Var.g;
        if (kx8Var == null) {
            return null;
        }
        ex8 ex8VarY = fx8Var.Y();
        ex8VarY.g = new k(kx8Var.contentType(), kx8Var.contentLength());
        fx8 fx8VarC = ex8VarY.c();
        int i2 = fx8VarC.d;
        if (i2 >= 200 && i2 < 300) {
            if (i2 == 204 || i2 == 205) {
                kx8Var.close();
                return n.a(null, fx8VarC);
            }
            j jVar = new j(kx8Var);
            try {
                return n.a(this.b.a(jVar), fx8VarC);
            } catch (Throwable th) {
                jVar.a();
                throw th;
            }
        }
        try {
            kx8Var.source().q0(new bt0());
            jx8 jx8Var = kx8.Companion;
            kx8Var.contentType();
            kx8Var.contentLength();
            jx8Var.getClass();
            o oVarA = n.a(fx8VarC);
            kx8Var.close();
            return oVarA;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                l8c.b(kx8Var, th2);
                throw th3;
            }
        }
    }

    public final void a(a aVar) {
        fy0 fy0Var;
        aVar.getClass();
        synchronized (this) {
            fy0Var = this.a;
            Unit unit = Unit.a;
        }
        fy0Var.enqueue(new l(this, aVar));
    }

    public final o a() {
        fy0 fy0Var;
        Object objH;
        synchronized (this) {
            fy0Var = this.a;
            Unit unit = Unit.a;
        }
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(a(fy0Var.execute()));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            boolean z = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("[execute] Failed to parse response:  ");
            sbA.append(thM809exceptionOrNullimpl.getLocalizedMessage());
            com.vungle.ads.internal.util.t.b("OkHttpCall", sbA.toString());
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        return (o) objH;
    }
}
