package com.cms.ad.sdk.auto;

import com.cms.ad.sdk.cache.SubSlotCacheManager;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.cms.ad.sdk.auto.AutoTaskManager$Companion$startAutoCheckCache$1", f = "AutoTaskManager.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, nl = {45}, s = {}, v = 2)
public final class AutoTaskManager$Companion$startAutoCheckCache$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $runNow;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoTaskManager$Companion$startAutoCheckCache$1(boolean z, Continuation<? super AutoTaskManager$Companion$startAutoCheckCache$1> continuation) {
        super(2, continuation);
        this.$runNow = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AutoTaskManager$Companion$startAutoCheckCache$1(this.$runNow, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AutoTaskManager$Companion$startAutoCheckCache$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            if (!this.$runNow) {
                this.label = 1;
                if (l8c.e(120000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
        }
        AdServiceConfig adServiceConfig = AdSdkCore.INSTANCE.getAdServiceConfig();
        if (adServiceConfig == null || !adServiceConfig.getPreloadSwitch()) {
            SubSlotCacheManager.INSTANCE.startAutoCheck();
        }
        return Unit.a;
    }
}
