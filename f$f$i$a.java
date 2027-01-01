package io.bidmachine.rendering.internal.controller;

import defpackage.a91;
import defpackage.gra;
import defpackage.j2b;
import defpackage.m55;
import defpackage.t78;
import defpackage.w3c;
import defpackage.ws1;
import defpackage.x20;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class f$f$i$a extends SuspendLambda implements Function2 {
    int a;
    private /* synthetic */ Object b;
    final /* synthetic */ d c;
    final /* synthetic */ String d;
    final /* synthetic */ String e;
    final /* synthetic */ Class f;
    final /* synthetic */ t78 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ a91 f3241h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f$f$i$a(d dVar, String str, String str2, Class cls, Continuation continuation, t78 t78Var, a91 a91Var) {
        super(2, continuation);
        this.c = dVar;
        this.d = str;
        this.e = str2;
        this.f = cls;
        this.g = t78Var;
        this.f3241h = a91Var;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation continuation) {
        return ((f$f$i$a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        f$f$i$a f_f_i_a = new f$f$i$a(this.c, this.d, this.e, this.f, continuation, this.g, this.f3241h);
        f_f_i_a.b = obj;
        return f_f_i_a;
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
            return Unit.a;
        }
        Object objE = x20.e(this.f, objP);
        if (objE == null) {
            d.j(this.c, this.e, this.d, this.f.getSimpleName());
            return Unit.a;
        }
        gra.a(new w3c(objE, ws1Var, this.g, this.f3241h));
        return Unit.a;
    }
}
