package com.newleaf.app.android.victor.util;

import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.fy8;
import defpackage.gi1;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.util.CommonNetWorkUtils$requestDomainSpeedTestBack$1", f = "CommonNetWorkUtils.kt", i = {}, l = {368}, m = "invokeSuspend", n = {}, nl = {369}, s = {}, v = 2)
final class CommonNetWorkUtils$requestDomainSpeedTestBack$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;

    public CommonNetWorkUtils$requestDomainSpeedTestBack$1(Continuation<? super CommonNetWorkUtils$requestDomainSpeedTestBack$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonNetWorkUtils$requestDomainSpeedTestBack$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CommonNetWorkUtils$requestDomainSpeedTestBack$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            gi1 gi1Var = (gi1) ji1.n(gi1.class);
            this.label = 1;
            obj = gi1Var.e(this);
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
        if (((BaseResp) obj).isResponceOk()) {
            fy8 fy8Var = fy8.j;
            synchronized (fy8Var) {
                z = fy8Var.d;
            }
            if (!z) {
                fy8Var.h("https://d1k8g7qaebqd28.cloudfront.net/");
            }
        }
        return Unit.a;
    }
}
