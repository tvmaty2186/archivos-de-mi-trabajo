package com.crazymaple.reelshort.novel.read.activity;

import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.novel.read.activity.NovelViewModel$getUnLockModel$1", f = "NovelViewModel.kt", i = {}, l = {1414}, m = "invokeSuspend", n = {}, nl = {1415}, s = {}, v = 2)
final class NovelViewModel$getUnLockModel$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ Function1<Throwable, Unit> $errorAction;
    final /* synthetic */ boolean $isForce;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ Function0<Unit> $successAction;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NovelViewModel$getUnLockModel$1(c cVar, String str, boolean z, boolean z2, Function1<? super Throwable, Unit> function1, Function0<Unit> function0, Continuation<? super NovelViewModel$getUnLockModel$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$bookId = str;
        this.$isRefresh = z;
        this.$isForce = z2;
        this.$errorAction = function1;
        this.$successAction = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NovelViewModel$getUnLockModel$1(this.this$0, this.$bookId, this.$isRefresh, this.$isForce, this.$errorAction, this.$successAction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NovelViewModel$getUnLockModel$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            c cVar = this.this$0;
            String str = this.$bookId;
            boolean z = this.$isRefresh;
            boolean z2 = this.$isForce;
            Function1<Throwable, Unit> function1 = this.$errorAction;
            Function0<Unit> function0 = this.$successAction;
            this.label = 1;
            if (c.E(cVar, str, z, z2, function1, function0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
