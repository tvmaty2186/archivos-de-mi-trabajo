package com.newleaf.app.android.victor.actor;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.actor.bean.ActorInfoEntity;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rea;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.actor.ActorDetailFragment$clickFollow$1", f = "ActorDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ActorDetailFragment$clickFollow$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActorInfoEntity $actorInfo;
    int label;
    final /* synthetic */ ActorDetailFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActorDetailFragment$clickFollow$1(ActorInfoEntity actorInfoEntity, ActorDetailFragment actorDetailFragment, Continuation<? super ActorDetailFragment$clickFollow$1> continuation) {
        super(2, continuation);
        this.$actorInfo = actorInfoEntity;
        this.this$0 = actorDetailFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ActorDetailFragment$clickFollow$1(this.$actorInfo, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((ActorDetailFragment$clickFollow$1) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        int iIs_follow = this.$actorInfo.is_follow();
        ActorInfoEntity actorInfoEntity = this.$actorInfo;
        if (iIs_follow == 1) {
            actorInfoEntity.set_follow(0);
            ActorInfoEntity actorInfoEntity2 = this.$actorInfo;
            actorInfoEntity2.setFans_num(actorInfoEntity2.getFans_num() - 1);
        } else {
            actorInfoEntity.set_follow(1);
            ActorInfoEntity actorInfoEntity3 = this.$actorInfo;
            actorInfoEntity3.setFans_num(actorInfoEntity3.getFans_num() + 1);
        }
        this.this$0.w(this.$actorInfo.is_follow() == 1);
        rea.g(R.string.network_exception_des);
        return Unit.a;
    }
}
