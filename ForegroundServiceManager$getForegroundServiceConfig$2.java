package com.newleaf.app.android.victor.notification;

import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.j2b;
import defpackage.m55;
import defpackage.n3b;
import defpackage.qp;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.notification.ForegroundServiceManager$getForegroundServiceConfig$2", f = "ForegroundServiceManager.kt", i = {}, l = {261}, m = "invokeSuspend", n = {}, nl = {262}, s = {}, v = 2)
final class ForegroundServiceManager$getForegroundServiceConfig$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;

    public ForegroundServiceManager$getForegroundServiceConfig$2(Continuation<? super ForegroundServiceManager$getForegroundServiceConfig$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForegroundServiceManager$getForegroundServiceConfig$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ForegroundServiceManager$getForegroundServiceConfig$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            n3b n3bVarC = qp.c();
            this.label = 1;
            obj = n3bVarC.d0(this);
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
        BaseResp baseResp = (BaseResp) obj;
        if (baseResp.isResponceOk()) {
            T t = baseResp.data;
            t.getClass();
            List<ForegroundServiceItem> conf_list = ((ForegroundServiceConfig) t).getConf_list();
            if (conf_list != null && !conf_list.isEmpty()) {
                T t2 = baseResp.data;
                t2.getClass();
                a.d = (ForegroundServiceConfig) t2;
                a.d();
                return Unit.a;
            }
        }
        throw new Exception("getForegroundServiceConfig error");
    }
}
