package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.publisher.MolocoAdError;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdLoadImpl$startLoadJob$1$2$onLoadTimeout$1", f = "AdLoad.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class d$d$a$c extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ o b;
    public final /* synthetic */ k0 c;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d$d$a$c(o oVar, k0 k0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a aVar, Continuation<? super d$d$a$c> continuation) {
        super(2, continuation);
        this.b = oVar;
        this.c = k0Var;
        this.d = aVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((d$d$a$c) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d$d$a$c(this.b, this.c, this.d, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        com.moloco.sdk.internal.ortb.model.b0 b0Var;
        m55.getCOROUTINE_SUSPENDED();
        com.moloco.sdk.internal.ortb.model.i iVar = null;
        if (this.a != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        o oVar = this.b;
        oVar.k = false;
        k0 k0Var = this.c;
        com.moloco.sdk.internal.e0 e0VarB = com.moloco.sdk.internal.f0.b(oVar.b, MolocoAdError.ErrorType.AD_LOAD_TIMEOUT_ERROR, this.d, kotlin.collections.b.d());
        o oVar2 = this.b;
        com.moloco.sdk.internal.ortb.model.z zVarA = o.a(oVar2, oVar2.m);
        if (zVarA != null && (b0Var = zVarA.d) != null) {
            iVar = b0Var.d;
        }
        ((q) k0Var).a(e0VarB, iVar);
        return Unit.a;
    }
}
