package com.newleaf.app.android.victor.interackPlayer.viewmodel;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.hall.bean.StatusBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$reportAdFinish$2", f = "InteractViewModel.kt", i = {1}, l = {EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_LOSS_VALUE, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_PAID_VALUE}, m = "invokeSuspend", n = {HandleInvocationsFromAdViewer.KEY_AD_DATA}, nl = {EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_IMPRESSION_VALUE, 921}, s = {"L$0"}, v = 2)
final class InteractViewModel$reportAdFinish$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $adPlayTime;
    final /* synthetic */ Integer $adType;
    final /* synthetic */ String $advId;
    Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$reportAdFinish$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$reportAdFinish$2$1", f = "InteractViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResp<StatusBean> $adData;
        int label;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(a aVar, BaseResp<StatusBean> baseResp, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = aVar;
            this.$adData = baseResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$adData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AdvUnlockEntity advUnlock;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            this.this$0.b.setValue(Boxing.boxInt(0));
            BaseResp<StatusBean> baseResp = this.$adData;
            if (baseResp != null && baseResp.isResponceOk()) {
                InteractEntity interactEntity = this.this$0.s;
                if (interactEntity != null && (advUnlock = interactEntity.getAdvUnlock()) != null) {
                    advUnlock.setAdv_used_times(advUnlock.getAdv_used_times() + 1);
                    int require_watch = advUnlock.getRequire_watch() - 1;
                    advUnlock.setRequire_watch(require_watch >= 0 ? require_watch : 0);
                }
                this.this$0.o();
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractViewModel$reportAdFinish$2(String str, Integer num, Integer num2, a aVar, Continuation<? super InteractViewModel$reportAdFinish$2> continuation) {
        super(2, continuation);
        this.$advId = str;
        this.$adPlayTime = num;
        this.$adType = num2;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InteractViewModel$reportAdFinish$2(this.$advId, this.$adPlayTime, this.$adType, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((InteractViewModel$reportAdFinish$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
    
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
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r7 = r7.L$0
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            kotlin.b.b(r8)
            goto L57
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L1d:
            kotlin.b.b(r8)
            goto L3b
        L21:
            kotlin.b.b(r8)
            java.lang.Class<n3b> r8 = defpackage.n3b.class
            java.lang.Object r8 = defpackage.ji1.n(r8)
            n3b r8 = (defpackage.n3b) r8
            java.lang.String r1 = r7.$advId
            java.lang.Integer r5 = r7.$adPlayTime
            java.lang.Integer r6 = r7.$adType
            r7.label = r4
            java.lang.Object r8 = r8.G0(r1, r5, r6, r7)
            if (r8 != r0) goto L3b
            goto L56
        L3b:
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$reportAdFinish$2$1 r4 = new com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$reportAdFinish$2$1
            com.newleaf.app.android.victor.interackPlayer.viewmodel.a r5 = r7.this$0
            r4.<init>(r5, r8, r2)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r1, r4, r7)
            if (r7 != r0) goto L57
        L56:
            return r0
        L57:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$reportAdFinish$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
