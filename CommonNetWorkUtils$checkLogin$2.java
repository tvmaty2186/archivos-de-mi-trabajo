package com.newleaf.app.android.victor.util;

import com.google.android.gms.ads.RequestConfiguration;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lws1;", "<anonymous>"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.util.CommonNetWorkUtils$checkLogin$2", f = "CommonNetWorkUtils.kt", i = {0, 1}, l = {79, 85}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext"}, nl = {80, -1}, s = {"L$0", "L$0"}, v = 2)
final class CommonNetWorkUtils$checkLogin$2 extends SuspendLambda implements Function2<ws1, Continuation<Object>, Object> {
    final /* synthetic */ Function2<ws1, Continuation<Object>, Object> $block;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CommonNetWorkUtils$checkLogin$2(Function2<? super ws1, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super CommonNetWorkUtils$checkLogin$2> continuation) {
        super(2, continuation);
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CommonNetWorkUtils$checkLogin$2 commonNetWorkUtils$checkLogin$2 = new CommonNetWorkUtils$checkLogin$2(this.$block, continuation);
        commonNetWorkUtils$checkLogin$2.L$0 = obj;
        return commonNetWorkUtils$checkLogin$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<Object> continuation) {
        return ((CommonNetWorkUtils$checkLogin$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ErrException {
        ws1 ws1Var = (ws1) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            this.L$0 = ws1Var;
            this.label = 1;
            obj = b.a(b.a, this);
            if (obj != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (!((Boolean) obj).booleanValue()) {
            throw new ErrException("-11", ji1.o(R.string.network_exception_des), null, 4, null);
        }
        Function2<ws1, Continuation<Object>, Object> function2 = this.$block;
        this.L$0 = SpillingKt.nullOutSpilledVariable(ws1Var);
        this.label = 2;
        Object objInvoke = function2.invoke(ws1Var, this);
        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
    }
}
