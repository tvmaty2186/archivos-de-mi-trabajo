package com.newleaf.app.android.victor.marketing;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.marketing.MarketingPopupBundleManager$scheduleRefreshTimer$1$1", f = "MarketingPopupBundleManager.kt", i = {}, l = {Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE}, m = "invokeSuspend", n = {}, nl = {Sdk.SDKError.Reason.MRAID_UNRECOGNIZED_COMMAND_VALUE}, s = {}, v = 2)
final class MarketingPopupBundleManager$scheduleRefreshTimer$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $delayMs;
    final /* synthetic */ long $timerGeneration;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarketingPopupBundleManager$scheduleRefreshTimer$1$1(long j, long j2, Continuation<? super MarketingPopupBundleManager$scheduleRefreshTimer$1$1> continuation) {
        super(2, continuation);
        this.$delayMs = j;
        this.$timerGeneration = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MarketingPopupBundleManager$scheduleRefreshTimer$1$1(this.$delayMs, this.$timerGeneration, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MarketingPopupBundleManager$scheduleRefreshTimer$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            long j = this.$delayMs;
            this.label = 1;
            if (l8c.e(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        if (this.$timerGeneration == a.e) {
            a.a.f("timer", false);
        }
        return Unit.a;
    }
}
