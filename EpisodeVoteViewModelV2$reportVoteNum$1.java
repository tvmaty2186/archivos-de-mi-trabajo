package com.newleaf.app.android.victor.common.vote.v2;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.common.vote.VoteBean;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.m55;
import defpackage.zy5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteViewModelV2$reportVoteNum$1", f = "EpisodeVoteViewModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class EpisodeVoteViewModelV2$reportVoteNum$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $requestId;
    final /* synthetic */ long $requestRevision;
    final /* synthetic */ Function1<BaseResp<VoteBean>, Unit> $result;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EpisodeVoteViewModelV2$reportVoteNum$1(long j, d dVar, long j2, Function1<? super BaseResp<VoteBean>, Unit> function1, Continuation<? super EpisodeVoteViewModelV2$reportVoteNum$1> continuation) {
        super(2, continuation);
        this.$requestId = j;
        this.this$0 = dVar;
        this.$requestRevision = j2;
        this.$result = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EpisodeVoteViewModelV2$reportVoteNum$1 episodeVoteViewModelV2$reportVoteNum$1 = new EpisodeVoteViewModelV2$reportVoteNum$1(this.$requestId, this.this$0, this.$requestRevision, this.$result, continuation);
        episodeVoteViewModelV2$reportVoteNum$1.L$0 = obj;
        return episodeVoteViewModelV2$reportVoteNum$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((EpisodeVoteViewModelV2$reportVoteNum$1) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ErrException errException = (ErrException) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        zy5 zy5Var = zy5.a;
        zy5.a.e("reelshort", "/api/video/book/vote exception==>" + errException);
        long j = this.$requestId;
        d dVar = this.this$0;
        if (j == dVar.s) {
            long j2 = this.$requestRevision;
            long j3 = dVar.r;
            if (j2 == j3) {
                dVar.r = j3 + 1;
                dVar.p = null;
                dVar.u = false;
            }
        }
        this.$result.invoke(null);
        return Unit.a;
    }
}
