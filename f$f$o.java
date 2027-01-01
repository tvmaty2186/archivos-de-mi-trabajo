package io.bidmachine.rendering.internal.controller;

import defpackage.ao;
import defpackage.gra;
import defpackage.j2b;
import defpackage.m55;
import defpackage.u3c;
import defpackage.ws1;
import defpackage.x20;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class f$f$o extends SuspendLambda implements Function2 {
    int a;
    private /* synthetic */ Object b;
    final /* synthetic */ d c;
    final /* synthetic */ String d;
    final /* synthetic */ String e;
    final /* synthetic */ Function0 f;
    final /* synthetic */ Class g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ ao f3244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ Function0 f3245i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f$f$o(d dVar, String str, String str2, Function0 function0, Class cls, Continuation continuation, ao aoVar, Function0 function1) {
        super(2, continuation);
        this.c = dVar;
        this.d = str;
        this.e = str2;
        this.f = function0;
        this.g = cls;
        this.f3244h = aoVar;
        this.f3245i = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation continuation) {
        return ((f$f$o) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        f$f$o f_f_o = new f$f$o(this.c, this.d, this.e, this.f, this.g, continuation, this.f3244h, this.f3245i);
        f_f_o.b = obj;
        return f_f_o;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        ws1 ws1Var = (ws1) this.b;
        Object objP = this.c.p(this.d);
        if (objP == null) {
            d.i(this.c, this.e, this.d);
            this.f.invoke();
            return Unit.a;
        }
        Object objE = x20.e(this.g, objP);
        if (objE != null) {
            gra.a(new u3c(objE, ws1Var, this.f, this.f3244h, this.f3245i, 1));
            return Unit.a;
        }
        d.j(this.c, this.e, this.d, this.g.getSimpleName());
        this.f.invoke();
        return Unit.a;
    }
}
