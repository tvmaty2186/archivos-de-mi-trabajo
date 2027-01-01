package com.newleaf.app.android.victor.hall.foryou.viewmodel;

import android.view.View;
import defpackage.j2b;
import defpackage.m55;
import defpackage.tt7;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouNewBookViewModel$mVideoListener$1$startPlay$1", f = "ForYouNewBookViewModel.kt", i = {}, l = {392}, m = "invokeSuspend", n = {}, nl = {393}, s = {}, v = 2)
final class ForYouNewBookViewModel$mVideoListener$1$startPlay$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $position;
    final /* synthetic */ View $renderView;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForYouNewBookViewModel$mVideoListener$1$startPlay$1(d dVar, int i2, View view, Continuation<? super ForYouNewBookViewModel$mVideoListener$1$startPlay$1> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
        this.$position = i2;
        this.$renderView = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForYouNewBookViewModel$mVideoListener$1$startPlay$1(this.this$0, this.$position, this.$renderView, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ForYouNewBookViewModel$mVideoListener$1$startPlay$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            b0 b0Var = this.this$0.y;
            tt7 tt7Var = new tt7(this.$position, this.$renderView);
            this.label = 1;
            if (b0Var.emit(tt7Var, this) == coroutine_suspended) {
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
