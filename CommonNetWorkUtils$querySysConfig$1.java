package com.newleaf.app.android.victor.util;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.bean.SysConfigInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.util.CommonNetWorkUtils$querySysConfig$1", f = "CommonNetWorkUtils.kt", i = {}, l = {339}, m = "invokeSuspend", n = {}, nl = {340}, s = {}, v = 2)
final class CommonNetWorkUtils$querySysConfig$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;

    public CommonNetWorkUtils$querySysConfig$1(Continuation<? super CommonNetWorkUtils$querySysConfig$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonNetWorkUtils$querySysConfig$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CommonNetWorkUtils$querySysConfig$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                b bVar = b.a;
                this.label = 1;
                obj = b.c(bVar, this);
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
            SysConfigInfo sysConfigInfo = (SysConfigInfo) obj;
            if (sysConfigInfo != null) {
                com.newleaf.app.android.victor.manager.k.k.w(sysConfigInfo);
                LiveEventBus.get(EventBusConfigKt.EVENT_SYS_CONFIG_UPDATE).post("");
            }
        } catch (Exception e) {
            yz0.n(e, "querySysConfig exception: ", "CommonNetWorkUtils");
        }
        return Unit.a;
    }
}
