package com.newleaf.app.android.victor.common.vote;

import android.animation.ObjectAnimator;
import android.view.View;
import com.newleaf.app.android.victor.R;
import defpackage.gf8;
import defpackage.j2b;
import defpackage.l8c;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.VoteContentViewHolder$votePopDismissAnimator$5", f = "VoteContentViewHolder.kt", i = {}, l = {390}, m = "invokeSuspend", n = {}, nl = {391}, s = {}, v = 2)
final class VoteContentViewHolder$votePopDismissAnimator$5 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ View $view;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoteContentViewHolder$votePopDismissAnimator$5(c cVar, View view, Continuation<? super VoteContentViewHolder$votePopDismissAnimator$5> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$view = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoteContentViewHolder$votePopDismissAnimator$5(this.this$0, this.$view, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VoteContentViewHolder$votePopDismissAnimator$5) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            this.label = 1;
            if (l8c.e(200L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        c cVar = this.this$0;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.$view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        gf8.e(objectAnimatorOfFloat, this.$view, R.id.tag_view_vote_pop_alpha_animator);
        cVar.f = objectAnimatorOfFloat;
        return Unit.a;
    }
}
