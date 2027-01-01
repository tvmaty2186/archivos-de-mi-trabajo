package com.newleaf.app.android.victor.common.vote.v2;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.common.vote.VoteBean;
import com.newleaf.app.android.victor.common.vote.VoteExpiredPopup;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$reportLikeNum$2", f = "EpisodeVoteViewModelV2.kt", i = {1}, l = {378, 381}, m = "invokeSuspend", n = {"resp"}, nl = {379, 394}, s = {"L$0"}, v = 2)
final class EpisodeVoteViewModelV2$reportLikeNum$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $recommend;
    final /* synthetic */ Function1<BaseResp<VoteBean>, Unit> $result;
    final /* synthetic */ String $voteId;
    Object L$0;
    int label;
    final /* synthetic */ d this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$reportLikeNum$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$reportLikeNum$2$1", f = "EpisodeVoteViewModelV2.kt", i = {0, 0}, l = {387}, m = "invokeSuspend", n = {"it", "$i$a$-let-EpisodeVoteViewModelV2$reportLikeNum$2$1$1"}, nl = {390}, s = {"L$0", "I$0"}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResp<VoteBean> $resp;
        final /* synthetic */ Function1<BaseResp<VoteBean>, Unit> $result;
        int I$0;
        Object L$0;
        int label;
        final /* synthetic */ d this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super BaseResp<VoteBean>, Unit> function1, BaseResp<VoteBean> baseResp, d dVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$result = function1;
            this.$resp = baseResp;
            this.this$0 = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$result, this.$resp, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                this.$result.invoke(this.$resp);
                if (this.$resp.isResponceOk() && this.$resp.data.getExpired()) {
                    LiveEventBus.get(EventBusConfigKt.EVENT_HIDE_BOOK_VOTE_ENTRANCE).post(Boxing.boxBoolean(true));
                    VoteExpiredPopup expired_popup = this.$resp.data.getExpired_popup();
                    if (expired_popup != null) {
                        b0 b0Var = this.this$0.f1945i;
                        expired_popup.setRankingPage(false);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(expired_popup);
                        this.I$0 = 0;
                        this.label = 1;
                        if (b0Var.emit(expired_popup, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EpisodeVoteViewModelV2$reportLikeNum$2(String str, String str2, String str3, d dVar, Function1<? super BaseResp<VoteBean>, Unit> function1, Continuation<? super EpisodeVoteViewModelV2$reportLikeNum$2> continuation) {
        super(2, continuation);
        this.$bookId = str;
        this.$voteId = str2;
        this.$recommend = str3;
        this.this$0 = dVar;
        this.$result = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EpisodeVoteViewModelV2$reportLikeNum$2(this.$bookId, this.$voteId, this.$recommend, this.this$0, this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EpisodeVoteViewModelV2$reportLikeNum$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006a, code lost:
    
        if (defpackage.ki1.S(r1, r4, r7) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r2) goto L17
            java.lang.Object r7 = r7.L$0
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            kotlin.b.b(r8)
            goto L6d
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r3
        L1d:
            kotlin.b.b(r8)
            goto L37
        L21:
            kotlin.b.b(r8)
            n3b r8 = defpackage.qp.c()
            java.lang.String r1 = r7.$bookId
            java.lang.String r5 = r7.$voteId
            java.lang.String r6 = r7.$recommend
            r7.label = r4
            java.lang.Object r8 = r8.d1(r1, r5, r6, r7)
            if (r8 != r0) goto L37
            goto L6c
        L37:
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            zy5 r1 = defpackage.zy5.a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "/api/video/book/vote resp==>"
            r1.<init>(r4)
            r1.append(r8)
            java.lang.String r1 = r1.toString()
            defpackage.zn4.a(r1)
            com.newleaf.app.android.victor.common.vote.v2.d r1 = r7.this$0
            r4 = 0
            r1.m = r4
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$reportLikeNum$2$1 r4 = new com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$reportLikeNum$2$1
            kotlin.jvm.functions.Function1<com.newleaf.app.android.victor.base.BaseResp<com.newleaf.app.android.victor.common.vote.VoteBean>, kotlin.Unit> r5 = r7.$result
            com.newleaf.app.android.victor.common.vote.v2.d r6 = r7.this$0
            r4.<init>(r5, r8, r6, r3)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r7.label = r2
            java.lang.Object r7 = defpackage.ki1.S(r1, r4, r7)
            if (r7 != r0) goto L6d
        L6c:
            return r0
        L6d:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$reportLikeNum$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
