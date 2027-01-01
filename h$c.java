package io.bidmachine.rendering.internal.meanbackground;

import android.view.View;
import defpackage.c33;
import defpackage.d33;
import defpackage.f4c;
import defpackage.j2b;
import defpackage.m55;
import defpackage.o3c;
import defpackage.rv;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
final class h$c extends SuspendLambda implements Function1 {
    int a;
    final /* synthetic */ long b;
    final /* synthetic */ c c;
    final /* synthetic */ CoroutineContext d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ c b;
        final /* synthetic */ CoroutineContext c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, CoroutineContext coroutineContext, Continuation continuation) {
            super(2, continuation);
            this.b = cVar;
            this.c = coroutineContext;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new a(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                View view = (View) this.b.g.get();
                if (view == null) {
                    return null;
                }
                c cVar = this.b;
                CoroutineContext coroutineContext = this.c;
                f4c f4cVar = cVar.c;
                this.a = 1;
                obj = f4cVar.a(coroutineContext, view, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return (o3c) obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h$c(long j, c cVar, CoroutineContext coroutineContext, Continuation continuation) {
        super(1, continuation);
        this.b = j;
        this.c = cVar;
        this.d = coroutineContext;
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Continuation continuation) {
        return ((h$c) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new h$c(this.b, this.c, this.d, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        c33 c33Var = d33.b;
        long jQ0 = rv.q0(this.b, DurationUnit.MILLISECONDS);
        a aVar = new a(this.c, this.d, null);
        this.a = 1;
        Object objL = kotlinx.coroutines.c.l(jQ0, aVar, this);
        return objL == coroutine_suspended ? coroutine_suspended : objL;
    }
}
