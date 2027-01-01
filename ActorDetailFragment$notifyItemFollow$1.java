package com.newleaf.app.android.victor.actor;

import android.text.TextUtils;
import com.newleaf.app.android.victor.actor.bean.ActorDetailEntity;
import com.newleaf.app.android.victor.actor.bean.ActorInfoEntity;
import defpackage.b46;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.actor.ActorDetailFragment$notifyItemFollow$1", f = "ActorDetailFragment.kt", i = {0, 0}, l = {143}, m = "invokeSuspend", n = {"cast", "$i$a$-let-ActorDetailFragment$notifyItemFollow$1$1"}, nl = {148}, s = {"L$0", "I$0"}, v = 2)
final class ActorDetailFragment$notifyItemFollow$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $eventMsg;
    final /* synthetic */ boolean $isFollowed;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ ActorDetailFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActorDetailFragment$notifyItemFollow$1(String str, ActorDetailFragment actorDetailFragment, boolean z, Continuation<? super ActorDetailFragment$notifyItemFollow$1> continuation) {
        super(2, continuation);
        this.$eventMsg = str;
        this.this$0 = actorDetailFragment;
        this.$isFollowed = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ActorDetailFragment$notifyItemFollow$1(this.$eventMsg, this.this$0, this.$isFollowed, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ActorDetailFragment$notifyItemFollow$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ActorDetailEntity actorDetailEntity;
        ActorInfoEntity actorInfo;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            String str = this.$eventMsg;
            if (str != null && str.length() != 0 && (actorDetailEntity = ((d) this.this$0.l()).m) != null && (actorInfo = actorDetailEntity.getActorInfo()) != null) {
                String str2 = this.$eventMsg;
                boolean z = this.$isFollowed;
                ActorDetailFragment actorDetailFragment = this.this$0;
                if (TextUtils.equals(str2, actorInfo.getActor_id())) {
                    actorInfo.set_follow(z ? 1 : 0);
                    pa2 pa2Var = ow2.a;
                    yg4 yg4Var = b46.a;
                    ActorDetailFragment$notifyItemFollow$1$1$1 actorDetailFragment$notifyItemFollow$1$1$1 = new ActorDetailFragment$notifyItemFollow$1$1$1(actorDetailFragment, actorInfo, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(actorInfo);
                    this.I$0 = 0;
                    this.label = 1;
                    if (ki1.S(yg4Var, actorDetailFragment$notifyItemFollow$1$1$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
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
