package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a.C0340a;
import defpackage.b46;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.StaticAdLoad$load$1", f = "StaticAdLoad.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
public final class F$a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ i b;
    public final /* synthetic */ long c;
    public final /* synthetic */ g d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F$a(i iVar, long j, g gVar, Continuation<? super F$a> continuation) {
        super(2, continuation);
        this.b = iVar;
        this.c = j;
        this.d = gVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((F$a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new F$a(this.b, this.c, this.d, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.a;
        if (i2 == 0) {
            kotlin.b.b(obj);
            i iVar = this.b;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a aVar = iVar.c;
            String str = iVar.a;
            long j = this.c;
            this.a = 1;
            aVar.getClass();
            pa2 pa2Var = ow2.a;
            obj = ki1.S(b46.a, aVar.new C0340a(str, j, null), this);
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
        com.moloco.sdk.internal.n0 n0Var = (com.moloco.sdk.internal.n0) obj;
        if (n0Var instanceof com.moloco.sdk.internal.m0) {
            this.b.g.j(Boxing.boxBoolean(true));
            g gVar = this.d;
            if (gVar != null) {
                gVar.a();
            }
        } else {
            if (!(n0Var instanceof com.moloco.sdk.internal.l0)) {
                l2c.g();
                return null;
            }
            g gVar2 = this.d;
            if (gVar2 != null) {
                gVar2.a((c) ((com.moloco.sdk.internal.l0) n0Var).a);
            }
        }
        return Unit.a;
    }
}
