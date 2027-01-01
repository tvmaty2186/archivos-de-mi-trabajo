package com.newleaf.app.android.victor.util;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.m55;
import defpackage.zi1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.util.CommonNetWorkUtils$login$2$1", f = "CommonNetWorkUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class CommonNetWorkUtils$login$2$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref$ObjectRef<zi1> $deferred;
    final /* synthetic */ b $this_runCatching;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonNetWorkUtils$login$2$1(Ref$ObjectRef<zi1> ref$ObjectRef, b bVar, Continuation<? super CommonNetWorkUtils$login$2$1> continuation) {
        super(2, continuation);
        this.$deferred = ref$ObjectRef;
        this.$this_runCatching = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CommonNetWorkUtils$login$2$1 commonNetWorkUtils$login$2$1 = new CommonNetWorkUtils$login$2$1(this.$deferred, this.$this_runCatching, continuation);
        commonNetWorkUtils$login$2$1.L$0 = obj;
        return commonNetWorkUtils$login$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((CommonNetWorkUtils$login$2$1) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (((kotlinx.coroutines.d) ((zi1) this.$deferred.element)).isActive()) {
            this.$this_runCatching.e(this.$deferred.element, false);
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_TIMEOUT).post("");
        }
        return Unit.a;
    }
}
