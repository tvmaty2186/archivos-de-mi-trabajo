package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.RewardTaskStatus;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mr6;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$refreshRewardTaskStatus$2", f = "PlayerViewModel.kt", i = {1}, l = {2605, 2610}, m = "invokeSuspend", n = {"resp"}, nl = {2609, 2617}, s = {"L$0"}, v = 2)
final class PlayerViewModel$refreshRewardTaskStatus$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.view.PlayerViewModel$refreshRewardTaskStatus$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$refreshRewardTaskStatus$2$1", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResp<RewardTaskStatus> $resp;
        int label;
        final /* synthetic */ h this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(h hVar, BaseResp<RewardTaskStatus> baseResp, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = hVar;
            this.$resp = baseResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$resp, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            RewardTaskStatus rewardTaskStatus = null;
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.this$0.b.setValue(Boxing.boxInt(0));
            EpisodeEntity episodeEntity = this.this$0.F;
            if (episodeEntity != null) {
                episodeEntity.setHas_unfinished_tasks(this.$resp.data.getHas_unfinished_tasks());
            }
            EpisodeEntity episodeEntity2 = this.this$0.F;
            if (episodeEntity2 != null) {
                episodeEntity2.setAdvUnlock(this.$resp.data.getAdvUnlock());
            }
            mr6 mr6Var = this.this$0.C1;
            BaseResp<RewardTaskStatus> baseResp = this.$resp;
            mr6Var.getClass();
            Object value = mr6Var.getValue();
            if (value != null) {
                RewardTaskStatus rewardTaskStatus2 = baseResp.data;
                rewardTaskStatus2.getClass();
                rewardTaskStatus = rewardTaskStatus2;
            }
            mr6Var.setValue(rewardTaskStatus);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$refreshRewardTaskStatus$2(h hVar, Continuation<? super PlayerViewModel$refreshRewardTaskStatus$2> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$refreshRewardTaskStatus$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$refreshRewardTaskStatus$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (defpackage.ki1.S(r1, r4, r7) == r0) goto L28;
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
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L18
            java.lang.Object r7 = r7.L$0
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            kotlin.b.b(r8)
            goto L88
        L18:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L1e:
            kotlin.b.b(r8)
            goto L51
        L22:
            kotlin.b.b(r8)
            com.newleaf.app.android.victor.player.view.h r8 = r7.this$0
            n3b r8 = com.newleaf.app.android.victor.player.view.h.n(r8)
            com.newleaf.app.android.victor.player.view.h r1 = r7.this$0
            com.newleaf.app.android.victor.player.bean.EpisodeEntity r1 = r1.F
            java.lang.String r5 = ""
            if (r1 == 0) goto L39
            java.lang.String r1 = r1.getBook_id()
            if (r1 != 0) goto L3a
        L39:
            r1 = r5
        L3a:
            com.newleaf.app.android.victor.player.view.h r6 = r7.this$0
            com.newleaf.app.android.victor.player.bean.EpisodeEntity r6 = r6.F
            if (r6 == 0) goto L48
            java.lang.String r6 = r6.getChapter_id()
            if (r6 != 0) goto L47
            goto L48
        L47:
            r5 = r6
        L48:
            r7.label = r4
            java.lang.Object r8 = r8.u(r1, r5, r7)
            if (r8 != r0) goto L51
            goto L72
        L51:
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            boolean r1 = r8.isResponceOk()
            if (r1 == 0) goto L73
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.player.view.PlayerViewModel$refreshRewardTaskStatus$2$1 r4 = new com.newleaf.app.android.victor.player.view.PlayerViewModel$refreshRewardTaskStatus$2$1
            com.newleaf.app.android.victor.player.view.h r5 = r7.this$0
            r4.<init>(r5, r8, r2)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r1, r4, r7)
            if (r7 != r0) goto L88
        L72:
            return r0
        L73:
            int r7 = r8.code
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "[AdPay] rewardGuide fail code="
            r8.<init>(r0)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.String r8 = "PlayDate"
            defpackage.rv.C(r8, r7)
        L88:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.view.PlayerViewModel$refreshRewardTaskStatus$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
