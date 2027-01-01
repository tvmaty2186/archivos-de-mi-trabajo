package io.bidmachine.rendering.internal.repository;

import android.graphics.BitmapFactory;
import android.net.Uri;
import defpackage.bf6;
import defpackage.eb3;
import defpackage.gu8;
import defpackage.hu8;
import defpackage.in7;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.ns1;
import defpackage.px8;
import defpackage.qza;
import defpackage.tc0;
import defpackage.ws1;
import defpackage.wwa;
import defpackage.xxb;
import defpackage.y02;
import io.bidmachine.rendering.internal.d;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b implements hu8 {
    public final Function0 a;
    public final ws1 b;
    public final d c;
    public final Lazy d;

    public b(Function0 function0, ws1 ws1Var, d dVar) {
        function0.getClass();
        ws1Var.getClass();
        dVar.getClass();
        this.a = function0;
        this.b = ws1Var;
        this.c = dVar;
        this.d = kotlin.a.b(new a.y(this));
    }

    public static final Exception a(b bVar) {
        bVar.getClass();
        return new Exception("Unknown error");
    }

    public static final Object f(b bVar, gu8 gu8Var, eb3 eb3Var, SuspendLambda suspendLambda) throws Throwable {
        Object objS = ki1.S((ns1) bVar.c.e.getValue(), new a.c(gu8Var, eb3Var, null), suspendLambda);
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    public static final Object g(b bVar, gu8 gu8Var, Object obj, SuspendLambda suspendLambda) throws Throwable {
        Object objS = ki1.S((ns1) bVar.c.e.getValue(), new a.d(gu8Var, obj, null), suspendLambda);
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(tc0 tc0Var, BitmapFactory.Options options, ContinuationImpl continuationImpl) throws Throwable {
        a.j jVar;
        if (continuationImpl instanceof a.j) {
            jVar = (a.j) continuationImpl;
            int i2 = jVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jVar.c = i2 - Integer.MIN_VALUE;
            } else {
                jVar = new a.j(this, continuationImpl);
            }
        } else {
            jVar = new a.j(this, continuationImpl);
        }
        Object objS = jVar.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = jVar.c;
        if (i3 == 0) {
            kotlin.b.b(objS);
            ns1 ns1VarA = this.c.a();
            a.k kVar = new a.k(this, tc0Var, options, null);
            jVar.c = 1;
            objS = ki1.S(ns1VarA, kVar, jVar);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objS);
        }
        return ((Result) objS).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(wwa wwaVar, Object obj, BitmapFactory.Options options, ContinuationImpl continuationImpl) throws Throwable {
        a.l lVar;
        if (continuationImpl instanceof a.l) {
            lVar = (a.l) continuationImpl;
            int i2 = lVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lVar.c = i2 - Integer.MIN_VALUE;
            } else {
                lVar = new a.l(this, continuationImpl);
            }
        } else {
            lVar = new a.l(this, continuationImpl);
        }
        Object objS = lVar.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = lVar.c;
        if (i3 == 0) {
            kotlin.b.b(objS);
            ns1 ns1VarB = this.c.b();
            a.m mVar = new a.m(this, wwaVar, obj, options, null);
            lVar.c = 1;
            objS = ki1.S(ns1VarB, mVar, lVar);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objS);
        }
        return ((Result) objS).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object d(wwa wwaVar, Object obj, ContinuationImpl continuationImpl) throws Throwable {
        a.x xVar;
        if (continuationImpl instanceof a.x) {
            xVar = (a.x) continuationImpl;
            int i2 = xVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xVar.c = i2 - Integer.MIN_VALUE;
            } else {
                xVar = new a.x(this, continuationImpl);
            }
        } else {
            xVar = new a.x(this, continuationImpl);
        }
        Object obj2 = xVar.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = xVar.c;
        Uri uri = null;
        if (i3 != 0) {
            if (i3 == 1) {
                kotlin.b.b(obj2);
                return ((Result) obj2).getValue();
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj2);
        List list = wwaVar.a;
        int i4 = xxb.a[wwaVar.b.ordinal()];
        if (i4 == 1) {
            xVar.c = 1;
            Object objH = h(list, obj, xVar);
            return objH == coroutine_suspended ? coroutine_suspended : objH;
        }
        if (i4 != 2) {
            l2c.g();
            return null;
        }
        String str = (String) CollectionsKt.P(list);
        str.getClass();
        try {
            px8 px8Var = Result.Companion;
            try {
                uri = Uri.parse(in7.t0(str));
            } catch (Throwable unused) {
            }
            if (uri != null) {
                return Result.m806constructorimpl(uri);
            }
            throw new Exception("Can't parse video stream url - ".concat(str));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(wwa wwaVar, ContinuationImpl continuationImpl) throws Throwable {
        a.h hVar;
        if (continuationImpl instanceof a.h) {
            hVar = (a.h) continuationImpl;
            int i2 = hVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.c = i2 - Integer.MIN_VALUE;
            } else {
                hVar = new a.h(this, continuationImpl);
            }
        } else {
            hVar = new a.h(this, continuationImpl);
        }
        Object objS = hVar.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = hVar.c;
        if (i3 == 0) {
            kotlin.b.b(objS);
            ns1 ns1VarB = this.c.b();
            a.i iVar = new a.i(this, wwaVar, null);
            hVar.c = 1;
            objS = ki1.S(ns1VarB, iVar, hVar);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objS);
        }
        return ((Result) objS).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(List list, Object obj, ContinuationImpl continuationImpl) throws Throwable {
        a.v vVar;
        if (continuationImpl instanceof a.v) {
            vVar = (a.v) continuationImpl;
            int i2 = vVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vVar.c = i2 - Integer.MIN_VALUE;
            } else {
                vVar = new a.v(this, continuationImpl);
            }
        } else {
            vVar = new a.v(this, continuationImpl);
        }
        Object objS = vVar.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = vVar.c;
        if (i3 == 0) {
            kotlin.b.b(objS);
            ns1 ns1VarB = this.c.b();
            a.w wVar = new a.w(this, list, obj, null);
            vVar.c = 1;
            objS = ki1.S(ns1VarB, wVar, vVar);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objS);
        }
        return ((Result) objS).getValue();
    }

    public final void i(bf6 bf6Var, Object obj, gu8 gu8Var) {
        bf6Var.getClass();
        obj.getClass();
        ki1.C(this.b, null, null, new a.e(this, bf6Var, obj, gu8Var, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(bf6 bf6Var, Object obj, ContinuationImpl continuationImpl) throws Throwable {
        a.f fVar;
        if (continuationImpl instanceof a.f) {
            fVar = (a.f) continuationImpl;
            int i2 = fVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.c = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new a.f(this, continuationImpl);
            }
        } else {
            fVar = new a.f(this, continuationImpl);
        }
        Object objS = fVar.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = fVar.c;
        if (i3 == 0) {
            kotlin.b.b(objS);
            ns1 ns1VarB = this.c.b();
            a.g gVar = new a.g(bf6Var, this, obj, null);
            fVar.c = 1;
            objS = ki1.S(ns1VarB, gVar, fVar);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objS);
        }
        return ((Result) objS).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(wwa wwaVar, Object obj, ContinuationImpl continuationImpl) throws Throwable {
        a.o oVar;
        if (continuationImpl instanceof a.o) {
            oVar = (a.o) continuationImpl;
            int i2 = oVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oVar.c = i2 - Integer.MIN_VALUE;
            } else {
                oVar = new a.o(this, continuationImpl);
            }
        } else {
            oVar = new a.o(this, continuationImpl);
        }
        Object objS = oVar.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = oVar.c;
        if (i3 == 0) {
            kotlin.b.b(objS);
            ns1 ns1VarB = this.c.b();
            a.p pVar = new a.p(this, wwaVar, obj, null);
            oVar.c = 1;
            objS = ki1.S(ns1VarB, pVar, oVar);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objS);
        }
        return ((Result) objS).getValue();
    }

    public final void l(wwa wwaVar, Object obj, gu8 gu8Var) {
        wwaVar.getClass();
        obj.getClass();
        ki1.C(this.b, null, null, new a.q(this, wwaVar, gu8Var, null), 3);
    }

    public final void m(wwa wwaVar, Object obj, qza qzaVar) {
        wwaVar.getClass();
        obj.getClass();
        ki1.C(this.b, null, null, new a.s(this, wwaVar, obj, qzaVar, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(bf6 bf6Var, Object obj, ContinuationImpl continuationImpl) throws Throwable {
        a.t tVar;
        if (continuationImpl instanceof a.t) {
            tVar = (a.t) continuationImpl;
            int i2 = tVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tVar.c = i2 - Integer.MIN_VALUE;
            } else {
                tVar = new a.t(this, continuationImpl);
            }
        } else {
            tVar = new a.t(this, continuationImpl);
        }
        Object objS = tVar.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = tVar.c;
        if (i3 == 0) {
            kotlin.b.b(objS);
            ns1 ns1VarB = this.c.b();
            a.u uVar = new a.u(bf6Var, this, obj, null);
            tVar.c = 1;
            objS = ki1.S(ns1VarB, uVar, tVar);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objS);
        }
        return ((Result) objS).getValue();
    }

    public final void o(Object obj) {
        obj.getClass();
        ki1.C(this.b, null, null, new a.A(this, obj, null), 3);
    }
}
