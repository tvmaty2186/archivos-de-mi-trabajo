package com.newleaf.app.android.victor.manager;

import defpackage.bt1;
import defpackage.j2b;
import defpackage.jc7;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.CountDownCore$CountDownTask$LifecycleLiveData$removeObserver$1$2", f = "CountDownCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class CountDownCore$CountDownTask$LifecycleLiveData$removeObserver$1$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ jc7 $observer;
    int label;
    final /* synthetic */ d this$0;
    final /* synthetic */ bt1 this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownCore$CountDownTask$LifecycleLiveData$removeObserver$1$2(d dVar, jc7 jc7Var, bt1 bt1Var, Continuation<? super CountDownCore$CountDownTask$LifecycleLiveData$removeObserver$1$2> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
        this.$observer = jc7Var;
        this.this$1 = bt1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CountDownCore$CountDownTask$LifecycleLiveData$removeObserver$1$2(this.this$0, this.$observer, this.this$1, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CountDownCore$CountDownTask$LifecycleLiveData$removeObserver$1$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        super/*vv5*/.removeObserver(this.$observer);
        bt1.a(this.this$1);
        return Unit.a;
    }
}
