package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.view.View;
import defpackage.av9;
import defpackage.j2b;
import defpackage.m55;
import defpackage.zr6;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastVideoPlayerKt$VastVideoPlayer$1$1$jobs$1", f = "VastVideoPlayer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class B$a extends SuspendLambda implements Function2<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.e, Continuation<? super Unit>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ zr6 c;
    public final /* synthetic */ zr6 d;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k e;
    public final /* synthetic */ av9 f;
    public final /* synthetic */ av9 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B$a(zr6 zr6Var, zr6 zr6Var2, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k kVar, av9 av9Var, av9 av9Var2, Continuation<? super B$a> continuation) {
        super(2, continuation);
        this.c = zr6Var;
        this.d = zr6Var2;
        this.e = kVar;
        this.f = av9Var;
        this.g = av9Var2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.e eVar, Continuation<? super Unit> continuation) {
        return ((B$a) create(eVar, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        B$a b$a = new B$a(this.c, this.d, this.e, this.f, this.g, continuation);
        b$a.b = obj;
        return b$a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.e eVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.e) this.b;
        Function1 function1 = (Function1) this.f.getValue();
        boolean z = eVar.a;
        boolean z2 = eVar.c;
        function1.invoke(Boxing.boxBoolean(z));
        this.c.setValue(Boxing.boxBoolean(eVar.a));
        this.d.setValue(Boxing.boxBoolean(z2));
        ((Function1) this.g.getValue()).invoke(Boxing.boxBoolean(eVar.b));
        View viewC = this.e.c();
        if (viewC != null) {
            viewC.setKeepScreenOn(z2);
        }
        return Unit.a;
    }
}
