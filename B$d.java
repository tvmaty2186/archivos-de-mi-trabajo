package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastVideoPlayerKt$VastVideoPlayer$2$1", f = "VastVideoPlayer.kt", i = {0, 1}, l = {Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE}, m = "invokeSuspend", n = {MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW}, s = {"L$0", "L$0"})
public final class B$d extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    public Object a;
    public int b;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B$d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k kVar, Continuation<? super B$d> continuation) {
        super(2, continuation);
        this.c = kVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((B$d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new B$d(this.c, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        View viewC;
        View view;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.b.b(obj);
            viewC = this.c.c();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k kVar = this.c;
            if (viewC != null) {
                viewC.setVisibility(4);
            }
            this.a = viewC;
            this.b = 1;
            if (kVar.e(this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            View view2 = (View) this.a;
            kotlin.b.b(obj);
            viewC = view2;
        } else {
            if (i2 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            view = (View) this.a;
            kotlin.b.b(obj);
        }
        if (view != null) {
            view.setVisibility(4);
        }
        if (view != null) {
            view.setVisibility(0);
        }
        return Unit.a;
        if (viewC != null) {
            viewC.setVisibility(0);
        }
        this.a = viewC;
        this.b = 2;
        if (l8c.e(50L, this) != coroutine_suspended) {
            view = viewC;
            if (view != null) {
                view.setVisibility(4);
            }
            if (view != null) {
                view.setVisibility(0);
            }
            return Unit.a;
        }
        return coroutine_suspended;
    }
}
