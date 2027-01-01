package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.zy5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$completePlayReward$1", f = "PlayerViewModel.kt", i = {0}, l = {3159}, m = "invokeSuspend", n = {"it"}, nl = {3160}, s = {"L$0"}, v = 2)
final class PlayerViewModel$completePlayReward$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$completePlayReward$1(h hVar, Continuation<? super PlayerViewModel$completePlayReward$1> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayerViewModel$completePlayReward$1 playerViewModel$completePlayReward$1 = new PlayerViewModel$completePlayReward$1(this.this$0, continuation);
        playerViewModel$completePlayReward$1.L$0 = obj;
        return playerViewModel$completePlayReward$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$completePlayReward$1) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ErrException errException = (ErrException) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            zy5.a.e("PlayDate", "complete play reward exception==>" + errException);
            this.L$0 = SpillingKt.nullOutSpilledVariable(errException);
            this.label = 1;
            if (l8c.e(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        this.this$0.Y1 = false;
        return Unit.a;
    }
}
