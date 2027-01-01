package com.newleaf.app.android.victor.webReward;

import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.m55;
import defpackage.qc4;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.webReward.WebJsFunctionHelper$process$54$1", f = "WebJsFunctionHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class WebJsFunctionHelper$process$54$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<String, Unit> $callToWeb;
    final /* synthetic */ WebProtocol $webProtocol;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WebJsFunctionHelper$process$54$1(Function1<? super String, Unit> function1, WebProtocol webProtocol, Continuation<? super WebJsFunctionHelper$process$54$1> continuation) {
        super(2, continuation);
        this.$callToWeb = function1;
        this.$webProtocol = webProtocol;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WebJsFunctionHelper$process$54$1 webJsFunctionHelper$process$54$1 = new WebJsFunctionHelper$process$54$1(this.$callToWeb, this.$webProtocol, continuation);
        webJsFunctionHelper$process$54$1.L$0 = obj;
        return webJsFunctionHelper$process$54$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((WebJsFunctionHelper$process$54$1) create(errException, continuation)).invokeSuspend(Unit.a);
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
        Function1<String, Unit> function1 = this.$callToWeb;
        String json = qc4.a.toJson(new NativeProtocol(this.$webProtocol.getId(), 2, "save image exception==>" + errException, this.$webProtocol.getName(), null));
        json.getClass();
        function1.invoke(json);
        return Unit.a;
    }
}
