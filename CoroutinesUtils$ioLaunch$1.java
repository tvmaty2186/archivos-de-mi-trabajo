package com.newleaf.app.android.victor.util;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.jl5;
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
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.util.CoroutinesUtils$ioLaunch$1", f = "CoroutinesUtils.kt", i = {0, 0, 0, 0, 0}, l = {37}, m = "invokeSuspend", n = {"$this$launch", "$this$tryCatch$iv", "it", "$i$f$tryCatch", "$i$a$-tryCatch-CoroutinesUtils$ioLaunch$1$1"}, nl = {Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"}, v = 2)
final class CoroutinesUtils$ioLaunch$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<ws1, Continuation<? super Unit>, Object> $block;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CoroutinesUtils$ioLaunch$1(Function2<? super ws1, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super CoroutinesUtils$ioLaunch$1> continuation) {
        super(2, continuation);
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoroutinesUtils$ioLaunch$1 coroutinesUtils$ioLaunch$1 = new CoroutinesUtils$ioLaunch$1(this.$block, continuation);
        coroutinesUtils$ioLaunch$1.L$0 = obj;
        return coroutinesUtils$ioLaunch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CoroutinesUtils$ioLaunch$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ws1 ws1Var = (ws1) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                Function2<ws1, Continuation<? super Unit>, Object> function2 = this.$block;
                this.L$0 = SpillingKt.nullOutSpilledVariable(ws1Var);
                this.L$1 = SpillingKt.nullOutSpilledVariable(ws1Var);
                this.L$2 = SpillingKt.nullOutSpilledVariable(ws1Var);
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 1;
                if (function2.invoke(ws1Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            Unit unit = Unit.a;
        } catch (Throwable th) {
            th.printStackTrace();
            jl5.t("Report task error: ", th.getMessage(), "CoroutinesUtils");
            Unit unit2 = Unit.a;
        }
        return Unit.a;
    }
}
