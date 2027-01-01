package com.newleaf.app.android.victor.common.vote.v2;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.common.vote.VoteBean;
import com.newleaf.app.android.victor.common.vote.VoteExpiredPopup;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import defpackage.cjb;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$reportVoteNum$2", f = "EpisodeVoteViewModelV2.kt", i = {1}, l = {331, 333}, m = "invokeSuspend", n = {"resp"}, nl = {332, 365}, s = {"L$0"}, v = 2)
final class EpisodeVoteViewModelV2$reportVoteNum$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ long $requestId;
    final /* synthetic */ long $requestRevision;
    final /* synthetic */ Function1<BaseResp<VoteBean>, Unit> $result;
    final /* synthetic */ int $vote;
    final /* synthetic */ String $voteId;
    Object L$0;
    int label;
    final /* synthetic */ d this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$reportVoteNum$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$reportVoteNum$2$1", f = "EpisodeVoteViewModelV2.kt", i = {0, 0}, l = {358}, m = "invokeSuspend", n = {"it", "$i$a$-let-EpisodeVoteViewModelV2$reportVoteNum$2$1$1"}, nl = {361}, s = {"L$0", "I$0"}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $requestId;
        final /* synthetic */ long $requestRevision;
        final /* synthetic */ BaseResp<VoteBean> $resp;
        final /* synthetic */ Function1<BaseResp<VoteBean>, Unit> $result;
        final /* synthetic */ int $vote;
        final /* synthetic */ String $voteId;
        int I$0;
        Object L$0;
        int label;
        final /* synthetic */ d this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(long j, d dVar, BaseResp<VoteBean> baseResp, long j2, Function1<? super BaseResp<VoteBean>, Unit> function1, int i2, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$requestId = j;
            this.this$0 = dVar;
            this.$resp = baseResp;
            this.$requestRevision = j2;
            this.$result = function1;
            this.$vote = i2;
            this.$voteId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$requestId, this.this$0, this.$resp, this.$requestRevision, this.$result, this.$vote, this.$voteId, continuation);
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
                if (this.$requestId == this.this$0.s && this.$resp.isResponceOk()) {
                    d dVar = this.this$0;
                    dVar.v++;
                    dVar.o = Boxing.boxBoolean(this.$resp.data.getExpired());
                }
                long j = this.$requestId;
                d dVar2 = this.this$0;
                if (j == dVar2.s) {
                    long j2 = this.$requestRevision;
                    long j3 = dVar2.r;
                    if (j2 == j3) {
                        dVar2.r = j3 + 1;
                        boolean zIsResponceOk = this.$resp.isResponceOk();
                        d dVar3 = this.this$0;
                        if (zIsResponceOk) {
                            dVar3.p = Boxing.boxInt(this.$resp.data.getTotal());
                        } else {
                            dVar3.p = null;
                        }
                        this.this$0.u = false;
                    }
                }
                this.$result.invoke(this.$resp);
                if (this.$resp.isResponceOk()) {
                    LiveEventBus.get(EventBusConfigKt.EVENT_WEB_REWARD_VOTE).post(Boxing.boxInt(-this.$vote));
                    LiveEventBus.get("event_vote_balance_update").post(new cjb(this.$voteId, this.$resp.data.getTotal()));
                    if (this.$resp.data.getExpired()) {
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
    public EpisodeVoteViewModelV2$reportVoteNum$2(String str, String str2, int i2, long j, d dVar, long j2, Function1<? super BaseResp<VoteBean>, Unit> function1, Continuation<? super EpisodeVoteViewModelV2$reportVoteNum$2> continuation) {
        super(2, continuation);
        this.$bookId = str;
        this.$voteId = str2;
        this.$vote = i2;
        this.$requestId = j;
        this.this$0 = dVar;
        this.$requestRevision = j2;
        this.$result = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EpisodeVoteViewModelV2$reportVoteNum$2(this.$bookId, this.$voteId, this.$vote, this.$requestId, this.this$0, this.$requestRevision, this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EpisodeVoteViewModelV2$reportVoteNum$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006f, code lost:
    
        if (defpackage.ki1.S(r15, r3, r14) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r14.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L16
            java.lang.Object r14 = r14.L$0
            com.newleaf.app.android.victor.base.BaseResp r14 = (com.newleaf.app.android.victor.base.BaseResp) r14
            kotlin.b.b(r15)
            goto L72
        L16:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r14)
            r14 = 0
            return r14
        L1d:
            kotlin.b.b(r15)
            goto L37
        L21:
            kotlin.b.b(r15)
            n3b r15 = defpackage.qp.c()
            java.lang.String r1 = r14.$bookId
            java.lang.String r4 = r14.$voteId
            int r5 = r14.$vote
            r14.label = r3
            java.lang.Object r15 = r15.c(r1, r4, r5, r14)
            if (r15 != r0) goto L37
            goto L71
        L37:
            r7 = r15
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            zy5 r15 = defpackage.zy5.a
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r1 = "/api/video/book/vote resp==>"
            r15.<init>(r1)
            r15.append(r7)
            java.lang.String r15 = r15.toString()
            defpackage.zn4.a(r15)
            pa2 r15 = defpackage.ow2.a
            yg4 r15 = defpackage.b46.a
            com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$reportVoteNum$2$1 r3 = new com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$reportVoteNum$2$1
            long r4 = r14.$requestId
            com.newleaf.app.android.victor.common.vote.v2.d r6 = r14.this$0
            long r8 = r14.$requestRevision
            kotlin.jvm.functions.Function1<com.newleaf.app.android.victor.base.BaseResp<com.newleaf.app.android.victor.common.vote.VoteBean>, kotlin.Unit> r10 = r14.$result
            int r11 = r14.$vote
            java.lang.String r12 = r14.$voteId
            r13 = 0
            r3.<init>(r4, r6, r7, r8, r10, r11, r12, r13)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r14.L$0 = r1
            r14.label = r2
            java.lang.Object r14 = defpackage.ki1.S(r15, r3, r14)
            if (r14 != r0) goto L72
        L71:
            return r0
        L72:
            kotlin.Unit r14 = kotlin.Unit.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$reportVoteNum$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
