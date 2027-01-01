package io.bidmachine.rendering.internal.meanbackground;

import android.view.View;
import defpackage.j2b;
import defpackage.m55;
import defpackage.y5c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
final class k$d extends SuspendLambda implements Function1 {
    int a;
    final /* synthetic */ e b;
    final /* synthetic */ View c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k$d(e eVar, View view, Continuation continuation) {
        super(1, continuation);
        this.b = eVar;
        this.c = view;
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Continuation continuation) {
        return ((k$d) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new k$d(this.b, this.c, continuation);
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
        e eVar = this.b;
        g gVar = eVar.b;
        y5c y5cVar = eVar.a;
        View view = this.c;
        y5cVar.getClass();
        View viewA = y5c.a(view);
        this.a = 1;
        Object objA = gVar.a(viewA, this);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }
}
