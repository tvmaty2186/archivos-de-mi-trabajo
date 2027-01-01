package com.newleaf.app.android.victor.webReward;

import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.webReward.WebJsFunctionHelper$updateUserInfo$1", f = "WebJsFunctionHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class WebJsFunctionHelper$updateUserInfo$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Throwable, Unit> $errorCallback;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WebJsFunctionHelper$updateUserInfo$1(Function1<? super Throwable, Unit> function1, Continuation<? super WebJsFunctionHelper$updateUserInfo$1> continuation) {
        super(2, continuation);
        this.$errorCallback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WebJsFunctionHelper$updateUserInfo$1 webJsFunctionHelper$updateUserInfo$1 = new WebJsFunctionHelper$updateUserInfo$1(this.$errorCallback, continuation);
        webJsFunctionHelper$updateUserInfo$1.L$0 = obj;
        return webJsFunctionHelper$updateUserInfo$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((WebJsFunctionHelper$updateUserInfo$1) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ErrException errException = (ErrException) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        rv.B("--WebJsFunctionHelper updateUserInfo exception=" + errException.getMessage() + "--");
        Function1<Throwable, Unit> function1 = this.$errorCallback;
        if (function1 != null) {
            function1.invoke(errException);
        }
        return Unit.a;
    }
}
