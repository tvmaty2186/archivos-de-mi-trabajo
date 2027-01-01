package io.bidmachine.iab.mraid;

import android.graphics.PointF;
import defpackage.b91;
import defpackage.bs8;
import defpackage.c91;
import defpackage.ck6;
import defpackage.fp6;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l92;
import defpackage.lu0;
import defpackage.m55;
import defpackage.ws1;
import defpackage.y81;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class MraidAdRedirectHandler$a extends SuspendLambda implements Function2 {
    int a;
    final /* synthetic */ io.bidmachine.iab.mraid.a b;
    final /* synthetic */ y81 c;
    final /* synthetic */ int d;
    final /* synthetic */ int e;
    final /* synthetic */ h f;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends Lambda implements Function0 {
        final /* synthetic */ b91 a;
        final /* synthetic */ PointF b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(b91 b91Var, PointF pointF) {
            super(0);
            this.a = b91Var;
            this.b = pointF;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            StringBuilder sb = new StringBuilder("SimulateClick: distribution=");
            sb.append(this.a);
            sb.append(", normalized=(");
            sb.append(this.b.x);
            sb.append(", ");
            return ij6.p(sb, this.b.y, ')');
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MraidAdRedirectHandler$a(io.bidmachine.iab.mraid.a aVar, y81 y81Var, int i2, int i3, h hVar, Continuation continuation) {
        super(2, continuation);
        this.b = aVar;
        this.c = y81Var;
        this.d = i2;
        this.e = i3;
        this.f = hVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation continuation) {
        return ((MraidAdRedirectHandler$a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MraidAdRedirectHandler$a(this.b, this.c, this.d, this.e, this.f, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.a;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                b91 b91Var = lu0.J((List) this.b.b.invoke()) ? bs8.c : ck6.c;
                c91 c91Var = this.b.g;
                y81 y81Var = this.c;
                c91Var.getClass();
                PointF pointFA = c91.a(y81Var, b91Var);
                a aVar = new a(b91Var, pointFA);
                fp6 fp6Var = e.a;
                fp6Var.getClass();
                l92.f(fp6Var, 3, "MraidAdRedirectHandler", aVar, null, 8);
                io.bidmachine.iab.mraid.a aVar2 = this.b;
                int i3 = this.d;
                int i4 = this.e;
                h hVar = this.f;
                this.a = 1;
                Object objS = ki1.S(aVar2.e, new MraidAdRedirectHandler$b(pointFA, i3, i4, aVar2, hVar, null), this);
                if (objS != m55.getCOROUTINE_SUSPENDED()) {
                    objS = Unit.a;
                }
                if (objS == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
        } catch (Exception unused) {
        } finally {
            this.b.f3163h.set(MraidAdRedirectHandler$Companion$a.a);
        }
        return Unit.a;
    }
}
