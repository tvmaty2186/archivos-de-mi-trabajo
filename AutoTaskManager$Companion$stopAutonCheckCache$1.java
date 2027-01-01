package com.cms.ad.sdk.auto;

import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.cache.SubSlotCacheManager;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.net.NetManager;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.jl5;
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
@DebugMetadata(c = "com.cms.ad.sdk.auto.AutoTaskManager$Companion$stopAutonCheckCache$1", f = "AutoTaskManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class AutoTaskManager$Companion$stopAutonCheckCache$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;

    public AutoTaskManager$Companion$stopAutonCheckCache$1(Continuation<? super AutoTaskManager$Companion$stopAutonCheckCache$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AutoTaskManager$Companion$stopAutonCheckCache$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AutoTaskManager$Companion$stopAutonCheckCache$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        Logger.Companion companion = Logger.INSTANCE;
        String tag = NetManager.INSTANCE.getTAG();
        if (AdSdkCoreKt.getDebugLog()) {
            dv9.w(new StringBuilder(" thread: "), " cache轮训关闭", jl5.h("CmsAdSdk_", tag));
        }
        SubSlotCacheManager.INSTANCE.stopAutoCheck();
        return Unit.a;
    }
}
