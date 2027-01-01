package com.newleaf.app.android.victor.common.vote;

import android.animation.ObjectAnimator;
import android.view.View;
import com.newleaf.app.android.victor.R;
import defpackage.c94;
import defpackage.gf8;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.p2b;
import defpackage.qjb;
import defpackage.sg5;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.VoteLikeItemViewHolder$handleHeatClick$1$1", f = "VoteLikeItemViewHolder.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, nl = {147}, s = {}, v = 2)
final class VoteLikeItemViewHolder$handleHeatClick$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ sg5 $this_run;
    int label;
    final /* synthetic */ qjb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoteLikeItemViewHolder$handleHeatClick$1$1(sg5 sg5Var, qjb qjbVar, Continuation<? super VoteLikeItemViewHolder$handleHeatClick$1$1> continuation) {
        super(2, continuation);
        this.$this_run = sg5Var;
        this.this$0 = qjbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoteLikeItemViewHolder$handleHeatClick$1$1(this.$this_run, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VoteLikeItemViewHolder$handleHeatClick$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String bookId;
        String voteId;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            this.label = 1;
            if (l8c.e(300L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        if (this.$this_run.q.getAlpha() != 0.0f) {
            qjb qjbVar = this.this$0;
            View view = this.$this_run.q;
            view.getClass();
            qjbVar.getClass();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(333L);
            gf8.e(objectAnimatorOfFloat, view, R.id.tag_view_vote_like_btn_alpha_animator);
        }
        qjb qjbVar2 = this.this$0;
        com.newleaf.app.android.victor.common.vote.v2.d dVar = qjbVar2.a;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = qjbVar2.e;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((CharSequence) entry.getKey()).length() > 0 && ((Number) entry.getValue()).intValue() > 0) {
                arrayList.add(kotlin.collections.b.h(new Pair("recommend_id", entry.getKey()), new Pair("num", entry.getValue())));
            }
        }
        linkedHashMap.clear();
        if (!arrayList.isEmpty()) {
            Arguments arguments = dVar.f1944h;
            String bookId2 = arguments != null ? arguments.getBookId() : null;
            if (bookId2 != null && bookId2.length() != 0) {
                Arguments arguments2 = dVar.f1944h;
                String voteId2 = arguments2 != null ? arguments2.getVoteId() : null;
                if (voteId2 != null && voteId2.length() != 0) {
                    Arguments arguments3 = dVar.f1944h;
                    String str = "";
                    if (arguments3 == null || (bookId = arguments3.getBookId()) == null) {
                        bookId = "";
                    }
                    Arguments arguments4 = dVar.f1944h;
                    if (arguments4 != null && (voteId = arguments4.getVoteId()) != null) {
                        str = voteId;
                    }
                    dVar.k(bookId, str, c94.H(arrayList), new p2b(20));
                }
            }
        }
        return Unit.a;
    }
}
