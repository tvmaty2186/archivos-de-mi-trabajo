package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.n;
import defpackage.as6;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.x39;
import defpackage.zr6;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.AdWebViewRendererKt$defaultAdWebViewRenderer$2$1$1$1$1$1", f = "AdWebViewRenderer.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {})
public final class b$c$a$a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ zr6 b;
    public final /* synthetic */ as6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b$c$a$a(zr6 zr6Var, as6 as6Var, Continuation<? super b$c$a$a> continuation) {
        super(2, continuation);
        this.b = zr6Var;
        this.c = as6Var;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((b$c$a$a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b$c$a$a(this.b, this.c, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.a;
        if (i2 == 0) {
            kotlin.b.b(obj);
            x39 x39VarI = androidx.compose.runtime.e.i(new com.moloco.sdk.acm.services.d(this.b, 18));
            n nVar = new n(this.c, 1);
            this.a = 1;
            if (x39VarI.collect(nVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }

    public static final boolean a(zr6 zr6Var) {
        return ((Boolean) zr6Var.getValue()).booleanValue();
    }
}
