package com.newleaf.app.android.victor.player.view;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.player.bean.CatalogList;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$refreshCatalogAfterDurationCardActivated$5", f = "PlayerViewModel.kt", i = {1, 1, 1}, l = {2146, 2158}, m = "invokeSuspend", n = {"catalogListResp", "newCatalogList", "refreshedEpisodeList"}, nl = {2147, 2197}, s = {"L$0", "L$1", "L$2"}, v = 2)
final class PlayerViewModel$refreshCatalogAfterDurationCardActivated$5 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ int $catalogStateGenerationAtRequest;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ h this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.view.PlayerViewModel$refreshCatalogAfterDurationCardActivated$5$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$refreshCatalogAfterDurationCardActivated$5$1", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bookId;
        final /* synthetic */ BaseResp<CatalogList> $catalogListResp;
        final /* synthetic */ int $catalogStateGenerationAtRequest;
        final /* synthetic */ List<CatalogBean> $newCatalogList;
        final /* synthetic */ List<EpisodeEntity> $refreshedEpisodeList;
        int label;
        final /* synthetic */ h this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(h hVar, String str, int i2, BaseResp<CatalogList> baseResp, List<CatalogBean> list, List<EpisodeEntity> list2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = hVar;
            this.$bookId = str;
            this.$catalogStateGenerationAtRequest = i2;
            this.$catalogListResp = baseResp;
            this.$newCatalogList = list;
            this.$refreshedEpisodeList = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$bookId, this.$catalogStateGenerationAtRequest, this.$catalogListResp, this.$newCatalogList, this.$refreshedEpisodeList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            PlayletEntity playletEntity = this.this$0.E;
            if (Intrinsics.b(playletEntity != null ? playletEntity.getBook_id() : null, this.$bookId)) {
                int i2 = this.$catalogStateGenerationAtRequest;
                h hVar = this.this$0;
                if (i2 == hVar.C0) {
                    hVar.P0 = this.$catalogListResp.data.getChapter_update_v2();
                    h hVar2 = this.this$0;
                    PlayletEntity playletEntity2 = hVar2.E;
                    if (playletEntity2 != null) {
                        playletEntity2.setLastCatalogUpdateTime(hVar2.P0);
                    }
                    PlayletEntity playletEntity3 = this.this$0.E;
                    if (playletEntity3 != null) {
                        playletEntity3.setCatalogList(CollectionsKt.r0(this.$newCatalogList));
                    }
                    h hVar3 = this.this$0;
                    CopyOnWriteArrayList copyOnWriteArrayList = hVar3.t;
                    List<CatalogBean> list = this.$newCatalogList;
                    synchronized (copyOnWriteArrayList) {
                        hVar3.t.clear();
                        hVar3.t.addAll(list);
                    }
                    EpisodeEntity episodeEntity = this.this$0.F;
                    if (episodeEntity == null || episodeEntity.getViewType() != 2) {
                        h hVar4 = this.this$0;
                        hVar4.r.setValue(hVar4.W().m(this.$refreshedEpisodeList));
                        LiveEventBus.get("catalogue_data_update").post(Boxing.boxInt(0));
                    } else {
                        h.r(this.this$0, this.$newCatalogList);
                        this.this$0.m0.setValue(Unit.a);
                    }
                    h hVar5 = this.this$0;
                    hVar5.O0 = hVar5.P0;
                    hVar5.B0 = this.$bookId;
                    hVar5.D0 = this.$catalogStateGenerationAtRequest;
                    return Unit.a;
                }
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$refreshCatalogAfterDurationCardActivated$5(h hVar, String str, int i2, Continuation<? super PlayerViewModel$refreshCatalogAfterDurationCardActivated$5> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$bookId = str;
        this.$catalogStateGenerationAtRequest = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$refreshCatalogAfterDurationCardActivated$5(this.this$0, this.$bookId, this.$catalogStateGenerationAtRequest, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$refreshCatalogAfterDurationCardActivated$5) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a9, code lost:
    
        if (defpackage.ki1.S(r12, r3, r11) == r0) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2a
            if (r1 == r3) goto L26
            if (r1 != r2) goto L1f
            java.lang.Object r0 = r11.L$2
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r0 = r11.L$1
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r11 = r11.L$0
            com.newleaf.app.android.victor.base.BaseResp r11 = (com.newleaf.app.android.victor.base.BaseResp) r11
            kotlin.b.b(r12)
            goto Lac
        L1f:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r11)
            r11 = 0
            return r11
        L26:
            kotlin.b.b(r12)
            goto L3e
        L2a:
            kotlin.b.b(r12)
            com.newleaf.app.android.victor.player.view.h r12 = r11.this$0
            n3b r12 = com.newleaf.app.android.victor.player.view.h.n(r12)
            java.lang.String r1 = r11.$bookId
            r11.label = r3
            java.lang.Object r12 = r12.K0(r1, r11)
            if (r12 != r0) goto L3e
            goto Lab
        L3e:
            r7 = r12
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            int r12 = r7.code
            if (r12 == 0) goto L65
            java.lang.String r11 = r11.$bookId
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "duration card catalog refresh fail,code="
            r0.<init>(r1)
            r0.append(r12)
            java.lang.String r12 = ",bookId="
            r0.append(r12)
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            java.lang.String r12 = "PlayDate"
            defpackage.rv.C(r12, r11)
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        L65:
            T r12 = r7.data
            com.newleaf.app.android.victor.player.bean.CatalogList r12 = (com.newleaf.app.android.victor.player.bean.CatalogList) r12
            java.util.List r8 = r12.getChapter_lists()
            com.newleaf.app.android.victor.player.view.h r12 = r11.this$0
            com.newleaf.app.android.victor.player.view.h.p(r12, r8)
            com.newleaf.app.android.victor.player.view.h r12 = r11.this$0
            java.lang.String r1 = r11.$bookId
            com.newleaf.app.android.victor.player.view.h.s(r12, r1, r8)
            com.newleaf.app.android.victor.player.view.h r12 = r11.this$0
            java.lang.String r1 = r11.$bookId
            java.util.ArrayList r9 = r12.y(r1, r8)
            pa2 r12 = defpackage.ow2.a
            yg4 r12 = defpackage.b46.a
            com.newleaf.app.android.victor.player.view.PlayerViewModel$refreshCatalogAfterDurationCardActivated$5$1 r3 = new com.newleaf.app.android.victor.player.view.PlayerViewModel$refreshCatalogAfterDurationCardActivated$5$1
            com.newleaf.app.android.victor.player.view.h r4 = r11.this$0
            java.lang.String r5 = r11.$bookId
            int r6 = r11.$catalogStateGenerationAtRequest
            r10 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r11.L$0 = r1
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r11.L$1 = r1
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r11.L$2 = r1
            r11.label = r2
            java.lang.Object r11 = defpackage.ki1.S(r12, r3, r11)
            if (r11 != r0) goto Lac
        Lab:
            return r0
        Lac:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.view.PlayerViewModel$refreshCatalogAfterDurationCardActivated$5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
