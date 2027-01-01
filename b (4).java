package coil.intercept;

import android.content.Context;
import defpackage.j2b;
import defpackage.jm9;
import defpackage.m55;
import defpackage.nl4;
import defpackage.o35;
import defpackage.oc3;
import defpackage.qh1;
import defpackage.vt4;
import defpackage.zt4;
import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements o35 {
    public final vt4 a;
    public final List b;
    public final int c;
    public final vt4 d;
    public final jm9 e;
    public final oc3 f;
    public final boolean g;

    public b(vt4 vt4Var, List list, int i2, vt4 vt4Var2, jm9 jm9Var, oc3 oc3Var, boolean z) {
        this.a = vt4Var;
        this.b = list;
        this.c = i2;
        this.d = vt4Var2;
        this.e = jm9Var;
        this.f = oc3Var;
        this.g = z;
    }

    public final void a(vt4 vt4Var, a aVar) {
        Context context = vt4Var.a;
        vt4 vt4Var2 = this.a;
        if (context != vt4Var2.a) {
            qh1.f("Interceptor '", aVar, "' cannot modify the request's context.");
            return;
        }
        if (vt4Var.b == nl4.c) {
            qh1.f("Interceptor '", aVar, "' cannot set the request's data to null.");
            return;
        }
        if (vt4Var.c != vt4Var2.c) {
            qh1.f("Interceptor '", aVar, "' cannot modify the request's target.");
        } else if (vt4Var.u != vt4Var2.u) {
            qh1.f("Interceptor '", aVar, "' cannot modify the request's lifecycle.");
        } else {
            if (vt4Var.v == vt4Var2.v) {
                return;
            }
            qh1.f("Interceptor '", aVar, "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(vt4 vt4Var, ContinuationImpl continuationImpl) throws Throwable {
        RealInterceptorChain$proceed$1 realInterceptorChain$proceed$1;
        a aVar;
        Object objD;
        if (continuationImpl instanceof RealInterceptorChain$proceed$1) {
            realInterceptorChain$proceed$1 = (RealInterceptorChain$proceed$1) continuationImpl;
            int i2 = realInterceptorChain$proceed$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                realInterceptorChain$proceed$1.label = i2 - Integer.MIN_VALUE;
            } else {
                realInterceptorChain$proceed$1 = new RealInterceptorChain$proceed$1(this, continuationImpl);
            }
        } else {
            realInterceptorChain$proceed$1 = new RealInterceptorChain$proceed$1(this, continuationImpl);
        }
        Object obj = realInterceptorChain$proceed$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = realInterceptorChain$proceed$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            List list = this.b;
            int i4 = this.c;
            if (i4 > 0) {
                a(vt4Var, (a) list.get(i4 - 1));
            }
            aVar = (a) list.get(i4);
            b bVar = new b(this.a, this.b, i4 + 1, vt4Var, this.e, this.f, this.g);
            realInterceptorChain$proceed$1.L$0 = this;
            realInterceptorChain$proceed$1.L$1 = aVar;
            realInterceptorChain$proceed$1.label = 1;
            objD = aVar.d(bVar, realInterceptorChain$proceed$1);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            a aVar2 = (a) realInterceptorChain$proceed$1.L$1;
            b bVar2 = (b) realInterceptorChain$proceed$1.L$0;
            kotlin.b.b(obj);
            aVar = aVar2;
            this = bVar2;
            objD = obj;
        }
        zt4 zt4Var = (zt4) objD;
        this.a(zt4Var.a(), aVar);
        return zt4Var;
    }
}
