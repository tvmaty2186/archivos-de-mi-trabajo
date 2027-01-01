package com.newleaf.app.android.victor.common.vote.v2;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.newleaf.app.android.victor.base.UIStatus;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.kp2;
import defpackage.m55;
import defpackage.u44;
import defpackage.ws1;
import defpackage.x39;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.b0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelViewModel$getRankPageV2$1", f = "EpisodeVoteChannelViewModel.kt", i = {}, l = {471}, m = "invokeSuspend", n = {}, nl = {472}, s = {}, v = 2)
final class EpisodeVoteChannelViewModel$getRankPageV2$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ int $pageType;
    final /* synthetic */ long $requestBalanceRevision;
    final /* synthetic */ long $retentionRequestId;
    final /* synthetic */ String $voteId;
    final /* synthetic */ int $votePage;
    int label;
    final /* synthetic */ c this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelViewModel$getRankPageV2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir3;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelViewModel$getRankPageV2$1$1", f = "EpisodeVoteChannelViewModel.kt", i = {1, 1, 1, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 8, 8, 8, 8, 9, 9, 9, 9}, l = {343, 362, 366, 389, 394, 397, TTAdConstant.DEEPLINK_FALLBACK_TYPE_CODE, TTAdConstant.VIDEO_INFO_CODE, TTAdConstant.TARGET_URL_NOT_CONTAINS_TTCLID_CODE, 423}, m = "invokeSuspend", n = {"resp", "$this$invokeSuspend_u24lambda_u240", "$i$a$-run-EpisodeVoteChannelViewModel$getRankPageV2$1$1$1", "resp", "$this$invokeSuspend_u24lambda_u240", "$i$a$-run-EpisodeVoteChannelViewModel$getRankPageV2$1$1$1", "resp", "$this$invokeSuspend_u24lambda_u240", "tabItems", "winsData", "it", "$i$a$-run-EpisodeVoteChannelViewModel$getRankPageV2$1$1$1", "$i$a$-let-EpisodeVoteChannelViewModel$getRankPageV2$1$1$1$4", "$i$a$-let-EpisodeVoteChannelViewModel$getRankPageV2$1$1$1$4$1", "resp", "$this$invokeSuspend_u24lambda_u240", "tabItems", "$i$a$-run-EpisodeVoteChannelViewModel$getRankPageV2$1$1$1", "resp", "$this$invokeSuspend_u24lambda_u240", "tabItems", "it", "$i$a$-run-EpisodeVoteChannelViewModel$getRankPageV2$1$1$1", "$i$a$-let-EpisodeVoteChannelViewModel$getRankPageV2$1$1$1$5", "resp", "$this$invokeSuspend_u24lambda_u240", "tabItems", "votePage", "$i$a$-run-EpisodeVoteChannelViewModel$getRankPageV2$1$1$1", "$i$a$-let-EpisodeVoteChannelViewModel$getRankPageV2$1$1$1$6", "resp", "$this$invokeSuspend_u24lambda_u240", "tabItems", "$i$a$-run-EpisodeVoteChannelViewModel$getRankPageV2$1$1$1", "resp", "$this$invokeSuspend_u24lambda_u240", "tabItems", "$i$a$-run-EpisodeVoteChannelViewModel$getRankPageV2$1$1$1", "resp", "$this$invokeSuspend_u24lambda_u240", "tabItems", "$i$a$-run-EpisodeVoteChannelViewModel$getRankPageV2$1$1$1"}, nl = {349, 363, 368, 390, 396, 398, TTAdConstant.DOWNLOAD_APP_INFO_CODE, TTAdConstant.PACKAGE_NAME_CODE, 420, 425}, s = {"L$0", "L$2", "I$0", "L$0", "L$2", "I$0", "L$0", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "L$0", "L$2", "L$3", "I$0", "L$0", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$2", "L$3", "I$0", "L$0", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "I$0"}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bookId;
        final /* synthetic */ int $pageType;
        final /* synthetic */ long $requestBalanceRevision;
        final /* synthetic */ long $retentionRequestId;
        final /* synthetic */ String $voteId;
        final /* synthetic */ int $votePage;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        final /* synthetic */ c this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, int i2, String str2, int i3, long j, c cVar, long j2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$voteId = str;
            this.$votePage = i2;
            this.$bookId = str2;
            this.$pageType = i3;
            this.$retentionRequestId = j;
            this.this$0 = cVar;
            this.$requestBalanceRevision = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$voteId, this.$votePage, this.$bookId, this.$pageType, this.$retentionRequestId, this.this$0, this.$requestBalanceRevision, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ir3Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:102:0x02f3 A[PHI: r0 r1 r2 r3 r4
          0x02f3: PHI (r0v16 int) = (r0v14 int), (r0v14 int), (r0v17 int) binds: [B:98:0x02cb, B:100:0x02ef, B:11:0x008c] A[DONT_GENERATE, DONT_INLINE]
          0x02f3: PHI (r1v24 java.util.List) = (r1v17 java.util.List), (r1v17 java.util.List), (r1v26 java.util.List) binds: [B:98:0x02cb, B:100:0x02ef, B:11:0x008c] A[DONT_GENERATE, DONT_INLINE]
          0x02f3: PHI (r2v18 com.newleaf.app.android.victor.common.vote.VoteRankPageResp) = 
          (r2v15 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
          (r2v15 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
          (r2v20 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
         binds: [B:98:0x02cb, B:100:0x02ef, B:11:0x008c] A[DONT_GENERATE, DONT_INLINE]
          0x02f3: PHI (r3v13 com.newleaf.app.android.victor.common.vote.v2.c) = 
          (r3v10 com.newleaf.app.android.victor.common.vote.v2.c)
          (r3v10 com.newleaf.app.android.victor.common.vote.v2.c)
          (r3v15 com.newleaf.app.android.victor.common.vote.v2.c)
         binds: [B:98:0x02cb, B:100:0x02ef, B:11:0x008c] A[DONT_GENERATE, DONT_INLINE]
          0x02f3: PHI (r4v9 com.newleaf.app.android.victor.base.BaseResp) = 
          (r4v6 com.newleaf.app.android.victor.base.BaseResp)
          (r4v6 com.newleaf.app.android.victor.base.BaseResp)
          (r4v11 com.newleaf.app.android.victor.base.BaseResp)
         binds: [B:98:0x02cb, B:100:0x02ef, B:11:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:104:0x02f9  */
        /* JADX WARN: Code duplicated, block: B:107:0x0322 A[PHI: r0 r1 r2 r3 r4
          0x0322: PHI (r0v18 int) = (r0v16 int), (r0v16 int), (r0v19 int) binds: [B:103:0x02f7, B:105:0x031e, B:10:0x0071] A[DONT_GENERATE, DONT_INLINE]
          0x0322: PHI (r1v27 java.util.List) = (r1v55 java.util.List), (r1v56 java.util.List), (r1v57 java.util.List) binds: [B:103:0x02f7, B:105:0x031e, B:10:0x0071] A[DONT_GENERATE, DONT_INLINE]
          0x0322: PHI (r2v21 com.newleaf.app.android.victor.common.vote.VoteRankPageResp) = 
          (r2v18 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
          (r2v18 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
          (r2v23 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
         binds: [B:103:0x02f7, B:105:0x031e, B:10:0x0071] A[DONT_GENERATE, DONT_INLINE]
          0x0322: PHI (r3v16 com.newleaf.app.android.victor.common.vote.v2.c) = 
          (r3v13 com.newleaf.app.android.victor.common.vote.v2.c)
          (r3v13 com.newleaf.app.android.victor.common.vote.v2.c)
          (r3v18 com.newleaf.app.android.victor.common.vote.v2.c)
         binds: [B:103:0x02f7, B:105:0x031e, B:10:0x0071] A[DONT_GENERATE, DONT_INLINE]
          0x0322: PHI (r4v12 com.newleaf.app.android.victor.base.BaseResp) = 
          (r4v9 com.newleaf.app.android.victor.base.BaseResp)
          (r4v9 com.newleaf.app.android.victor.base.BaseResp)
          (r4v14 com.newleaf.app.android.victor.base.BaseResp)
         binds: [B:103:0x02f7, B:105:0x031e, B:10:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:109:0x0328  */
        /* JADX WARN: Code duplicated, block: B:114:0x0367 A[PHI: r0 r1 r2 r3 r4
          0x0367: PHI (r0v20 int) = (r0v18 int), (r0v18 int), (r0v18 int), (r0v21 int) binds: [B:108:0x0326, B:110:0x032a, B:112:0x0363, B:9:0x0056] A[DONT_GENERATE, DONT_INLINE]
          0x0367: PHI (r1v32 java.util.List) = (r1v51 java.util.List), (r1v52 java.util.List), (r1v53 java.util.List), (r1v54 java.util.List) binds: [B:108:0x0326, B:110:0x032a, B:112:0x0363, B:9:0x0056] A[DONT_GENERATE, DONT_INLINE]
          0x0367: PHI (r2v24 com.newleaf.app.android.victor.common.vote.VoteRankPageResp) = 
          (r2v21 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
          (r2v21 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
          (r2v21 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
          (r2v26 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
         binds: [B:108:0x0326, B:110:0x032a, B:112:0x0363, B:9:0x0056] A[DONT_GENERATE, DONT_INLINE]
          0x0367: PHI (r3v19 com.newleaf.app.android.victor.common.vote.v2.c) = 
          (r3v16 com.newleaf.app.android.victor.common.vote.v2.c)
          (r3v16 com.newleaf.app.android.victor.common.vote.v2.c)
          (r3v16 com.newleaf.app.android.victor.common.vote.v2.c)
          (r3v21 com.newleaf.app.android.victor.common.vote.v2.c)
         binds: [B:108:0x0326, B:110:0x032a, B:112:0x0363, B:9:0x0056] A[DONT_GENERATE, DONT_INLINE]
          0x0367: PHI (r4v15 com.newleaf.app.android.victor.base.BaseResp) = 
          (r4v12 com.newleaf.app.android.victor.base.BaseResp)
          (r4v12 com.newleaf.app.android.victor.base.BaseResp)
          (r4v12 com.newleaf.app.android.victor.base.BaseResp)
          (r4v17 com.newleaf.app.android.victor.base.BaseResp)
         binds: [B:108:0x0326, B:110:0x032a, B:112:0x0363, B:9:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:116:0x036d  */
        /* JADX WARN: Code duplicated, block: B:118:0x0381  */
        /* JADX WARN: Code duplicated, block: B:121:0x03ac A[PHI: r0 r1 r2 r3 r4
          0x03ac: PHI (r0v22 int) = (r0v20 int), (r0v20 int), (r0v20 int), (r0v23 int) binds: [B:115:0x036b, B:117:0x037f, B:119:0x03a9, B:8:0x003f] A[DONT_GENERATE, DONT_INLINE]
          0x03ac: PHI (r1v37 java.util.List) = (r1v47 java.util.List), (r1v48 java.util.List), (r1v49 java.util.List), (r1v50 java.util.List) binds: [B:115:0x036b, B:117:0x037f, B:119:0x03a9, B:8:0x003f] A[DONT_GENERATE, DONT_INLINE]
          0x03ac: PHI (r2v27 com.newleaf.app.android.victor.common.vote.VoteRankPageResp) = 
          (r2v24 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
          (r2v24 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
          (r2v24 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
          (r2v29 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
         binds: [B:115:0x036b, B:117:0x037f, B:119:0x03a9, B:8:0x003f] A[DONT_GENERATE, DONT_INLINE]
          0x03ac: PHI (r3v22 com.newleaf.app.android.victor.common.vote.v2.c) = 
          (r3v19 com.newleaf.app.android.victor.common.vote.v2.c)
          (r3v19 com.newleaf.app.android.victor.common.vote.v2.c)
          (r3v19 com.newleaf.app.android.victor.common.vote.v2.c)
          (r3v24 com.newleaf.app.android.victor.common.vote.v2.c)
         binds: [B:115:0x036b, B:117:0x037f, B:119:0x03a9, B:8:0x003f] A[DONT_GENERATE, DONT_INLINE]
          0x03ac: PHI (r4v18 com.newleaf.app.android.victor.base.BaseResp) = 
          (r4v15 com.newleaf.app.android.victor.base.BaseResp)
          (r4v15 com.newleaf.app.android.victor.base.BaseResp)
          (r4v15 com.newleaf.app.android.victor.base.BaseResp)
          (r4v20 com.newleaf.app.android.victor.base.BaseResp)
         binds: [B:115:0x036b, B:117:0x037f, B:119:0x03a9, B:8:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:123:0x03b3  */
        /* JADX WARN: Code duplicated, block: B:128:0x03e2  */
        /* JADX WARN: Code duplicated, block: B:135:0x0422  */
        /* JADX WARN: Code duplicated, block: B:14:0x00d3 A[PHI: r0 r1 r2 r3
          0x00d3: PHI (r0v12 int) = (r0v10 int), (r0v13 int) binds: [B:44:0x01c1, B:13:0x00c2] A[DONT_GENERATE, DONT_INLINE]
          0x00d3: PHI (r1v13 com.newleaf.app.android.victor.common.vote.VoteRankPageResp) = 
          (r1v10 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
          (r1v16 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
         binds: [B:44:0x01c1, B:13:0x00c2] A[DONT_GENERATE, DONT_INLINE]
          0x00d3: PHI (r2v11 com.newleaf.app.android.victor.common.vote.v2.c) = (r2v8 com.newleaf.app.android.victor.common.vote.v2.c), (r2v14 com.newleaf.app.android.victor.common.vote.v2.c) binds: [B:44:0x01c1, B:13:0x00c2] A[DONT_GENERATE, DONT_INLINE]
          0x00d3: PHI (r3v6 com.newleaf.app.android.victor.base.BaseResp) = (r3v3 com.newleaf.app.android.victor.base.BaseResp), (r3v9 com.newleaf.app.android.victor.base.BaseResp) binds: [B:44:0x01c1, B:13:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:22:0x0113  */
        /* JADX WARN: Code duplicated, block: B:24:0x0125  */
        /* JADX WARN: Code duplicated, block: B:26:0x012f  */
        /* JADX WARN: Code duplicated, block: B:27:0x0138  */
        /* JADX WARN: Code duplicated, block: B:30:0x0143  */
        /* JADX WARN: Code duplicated, block: B:31:0x0145  */
        /* JADX WARN: Code duplicated, block: B:34:0x0150  */
        /* JADX WARN: Code duplicated, block: B:38:0x0191  */
        /* JADX WARN: Code duplicated, block: B:41:0x01a5  */
        /* JADX WARN: Code duplicated, block: B:42:0x01ad  */
        /* JADX WARN: Code duplicated, block: B:48:0x01d2  */
        /* JADX WARN: Code duplicated, block: B:50:0x01da  */
        /* JADX WARN: Code duplicated, block: B:51:0x01dc  */
        /* JADX WARN: Code duplicated, block: B:54:0x01ea  */
        /* JADX WARN: Code duplicated, block: B:57:0x01f6 A[LOOP:0: B:55:0x01f0->B:57:0x01f6, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:60:0x0214  */
        /* JADX WARN: Code duplicated, block: B:61:0x0217  */
        /* JADX WARN: Code duplicated, block: B:65:0x0222  */
        /* JADX WARN: Code duplicated, block: B:67:0x022a  */
        /* JADX WARN: Code duplicated, block: B:70:0x0237  */
        /* JADX WARN: Code duplicated, block: B:73:0x0243 A[LOOP:1: B:71:0x023d->B:73:0x0243, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:76:0x0260  */
        /* JADX WARN: Code duplicated, block: B:77:0x0263  */
        /* JADX WARN: Code duplicated, block: B:81:0x026e  */
        /* JADX WARN: Code duplicated, block: B:84:0x0277  */
        /* JADX WARN: Code duplicated, block: B:87:0x0286  */
        /* JADX WARN: Code duplicated, block: B:88:0x0289  */
        /* JADX WARN: Code duplicated, block: B:91:0x0294  */
        /* JADX WARN: Code duplicated, block: B:94:0x02bd A[PHI: r0 r1 r2 r3 r4
          0x02bd: PHI (r0v14 int) = (r0v12 int), (r0v12 int), (r0v12 int), (r0v15 int) binds: [B:80:0x026c, B:90:0x0292, B:92:0x02b9, B:12:0x00a3] A[DONT_GENERATE, DONT_INLINE]
          0x02bd: PHI (r1v17 java.util.List) = (r1v58 java.util.List), (r1v59 java.util.List), (r1v60 java.util.List), (r1v61 java.util.List) binds: [B:80:0x026c, B:90:0x0292, B:92:0x02b9, B:12:0x00a3] A[DONT_GENERATE, DONT_INLINE]
          0x02bd: PHI (r2v15 com.newleaf.app.android.victor.common.vote.VoteRankPageResp) = 
          (r2v12 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
          (r2v12 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
          (r2v12 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
          (r2v17 com.newleaf.app.android.victor.common.vote.VoteRankPageResp)
         binds: [B:80:0x026c, B:90:0x0292, B:92:0x02b9, B:12:0x00a3] A[DONT_GENERATE, DONT_INLINE]
          0x02bd: PHI (r3v10 com.newleaf.app.android.victor.common.vote.v2.c) = 
          (r3v7 com.newleaf.app.android.victor.common.vote.v2.c)
          (r3v7 com.newleaf.app.android.victor.common.vote.v2.c)
          (r3v7 com.newleaf.app.android.victor.common.vote.v2.c)
          (r3v12 com.newleaf.app.android.victor.common.vote.v2.c)
         binds: [B:80:0x026c, B:90:0x0292, B:92:0x02b9, B:12:0x00a3] A[DONT_GENERATE, DONT_INLINE]
          0x02bd: PHI (r4v6 com.newleaf.app.android.victor.base.BaseResp) = 
          (r4v5 com.newleaf.app.android.victor.base.BaseResp)
          (r4v5 com.newleaf.app.android.victor.base.BaseResp)
          (r4v5 com.newleaf.app.android.victor.base.BaseResp)
          (r4v8 com.newleaf.app.android.victor.base.BaseResp)
         binds: [B:80:0x026c, B:90:0x0292, B:92:0x02b9, B:12:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:96:0x02c5  */
        /* JADX WARN: Code duplicated, block: B:97:0x02ca  */
        /* JADX WARN: Code duplicated, block: B:99:0x02cd  */
        /* JADX WARN: Code restructure failed: missing block: B:131:0x041c, code lost:
        
            if (r3.emit(r7, r23) == r6) goto L132;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r24) throws com.newleaf.app.android.victor.net.exception.ErrException {
            /*
                Method dump skipped, instruction units count: 1092
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelViewModel$getRankPageV2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelViewModel$getRankPageV2$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir3;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelViewModel$getRankPageV2$1$2", f = "EpisodeVoteChannelViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $requestBalanceRevision;
        final /* synthetic */ long $retentionRequestId;
        int label;
        final /* synthetic */ c this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(long j, c cVar, long j2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$retentionRequestId = j;
            this.this$0 = cVar;
            this.$requestBalanceRevision = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$retentionRequestId, this.this$0, this.$requestBalanceRevision, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ir3Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            long j = this.$retentionRequestId;
            c cVar = this.this$0;
            if (j == cVar.O) {
                boolean z = this.$requestBalanceRevision == cVar.P;
                cVar.L = null;
                cVar.N = null;
                if (z) {
                    cVar.M = null;
                }
            }
            cVar.I = true;
            cVar.g.setValue(UIStatus.STATE_SHOW_LOADING);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelViewModel$getRankPageV2$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lir3;", "", "", "it", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelViewModel$getRankPageV2$1$3", f = "EpisodeVoteChannelViewModel.kt", i = {}, l = {442}, m = "invokeSuspend", n = {}, nl = {443}, s = {}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements u44 {
        int label;
        final /* synthetic */ c this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(c cVar, Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
            this.this$0 = cVar;
        }

        @Override // defpackage.u44
        public final Object invoke(ir3 ir3Var, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass3(this.this$0, continuation).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                c cVar = this.this$0;
                cVar.I = false;
                b0 b0Var = cVar.t;
                Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                this.label = 1;
                if (b0Var.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            this.this$0.g.setValue(UIStatus.STATE_HIDE_LOADING);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelViewModel$getRankPageV2$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lir3;", "", "", "it", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelViewModel$getRankPageV2$1$4", f = "EpisodeVoteChannelViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass4 extends SuspendLambda implements u44 {
        final /* synthetic */ long $requestBalanceRevision;
        final /* synthetic */ long $retentionRequestId;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ c this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(long j, c cVar, long j2, Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
            this.$retentionRequestId = j;
            this.this$0 = cVar;
            this.$requestBalanceRevision = j2;
        }

        @Override // defpackage.u44
        public final Object invoke(ir3 ir3Var, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$retentionRequestId, this.this$0, this.$requestBalanceRevision, continuation);
            anonymousClass4.L$0 = th;
            return anonymousClass4.invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            long j = this.$retentionRequestId;
            c cVar = this.this$0;
            if (j == cVar.O) {
                boolean z = this.$requestBalanceRevision == cVar.P;
                cVar.L = null;
                cVar.N = null;
                if (z) {
                    cVar.M = null;
                }
            }
            kp2 kp2Var = new kp2(cVar, 16);
            cVar.getClass();
            com.newleaf.app.android.victor.base.mvvm.a.e(th, "/api/video/book/rankPageV2", kp2Var);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelViewModel$getRankPageV2$1$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelViewModel$getRankPageV2$1$5", f = "EpisodeVoteChannelViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(obj, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                kotlin.b.b(obj);
                return Unit.a;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpisodeVoteChannelViewModel$getRankPageV2$1(String str, int i2, String str2, int i3, long j, c cVar, long j2, Continuation<? super EpisodeVoteChannelViewModel$getRankPageV2$1> continuation) {
        super(2, continuation);
        this.$voteId = str;
        this.$votePage = i2;
        this.$bookId = str2;
        this.$pageType = i3;
        this.$retentionRequestId = j;
        this.this$0 = cVar;
        this.$requestBalanceRevision = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EpisodeVoteChannelViewModel$getRankPageV2$1(this.$voteId, this.$votePage, this.$bookId, this.$pageType, this.$retentionRequestId, this.this$0, this.$requestBalanceRevision, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EpisodeVoteChannelViewModel$getRankPageV2$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            j jVar = new j(new g(new h(new x39(new AnonymousClass1(this.$voteId, this.$votePage, this.$bookId, this.$pageType, this.$retentionRequestId, this.this$0, this.$requestBalanceRevision, null)), new AnonymousClass2(this.$retentionRequestId, this.this$0, this.$requestBalanceRevision, null)), new AnonymousClass3(this.this$0, null)), new AnonymousClass4(this.$retentionRequestId, this.this$0, this.$requestBalanceRevision, null));
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(null);
            this.label = 1;
            if (kotlinx.coroutines.flow.e.f(jVar, anonymousClass5, this) == coroutine_suspended) {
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
