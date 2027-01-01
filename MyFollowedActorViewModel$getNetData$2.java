package com.newleaf.app.android.victor.profile.actor;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import defpackage.j2b;
import defpackage.m55;
import defpackage.o57;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import net.premiumads.sdk.PremiumAdConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.actor.MyFollowedActorViewModel$getNetData$2", f = "MyFollowedActorViewModel.kt", i = {0, 1, 1}, l = {55, 58}, m = "invokeSuspend", n = {"page", "ret", "page"}, nl = {54, PremiumAdConstants.ERROR_PREMIUMADS_NOT_INITIALIZED}, s = {"I$0", "L$0", "I$0"}, v = 2)
final class MyFollowedActorViewModel$getNetData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.profile.actor.MyFollowedActorViewModel$getNetData$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.profile.actor.MyFollowedActorViewModel$getNetData$2$1", f = "MyFollowedActorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isRefresh;
        final /* synthetic */ int $page;
        final /* synthetic */ BaseResp<MyFollowedActorData> $ret;
        int label;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, a aVar, BaseResp<MyFollowedActorData> baseResp, int i2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isRefresh = z;
            this.this$0 = aVar;
            this.$ret = baseResp;
            this.$page = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$isRefresh, this.this$0, this.$ret, this.$page, continuation);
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
            b.b(obj);
            boolean z = this.$isRefresh;
            a aVar = this.this$0;
            if (z) {
                aVar.k = 1;
                ObservableArrayList observableArrayList = aVar.g;
                MyFollowedActorData myFollowedActorData = this.$ret.data;
                myFollowedActorData.getClass();
                List<FollowedActorEntity> actor_list = myFollowedActorData.getActor_list();
                if (actor_list == null) {
                    actor_list = EmptyList.INSTANCE;
                }
                observableArrayList.setNewData(actor_list);
            } else {
                aVar.k++;
                ObservableArrayList observableArrayList2 = aVar.g;
                MyFollowedActorData myFollowedActorData2 = this.$ret.data;
                myFollowedActorData2.getClass();
                List<FollowedActorEntity> actor_list2 = myFollowedActorData2.getActor_list();
                if (actor_list2 == null) {
                    actor_list2 = EmptyList.INSTANCE;
                }
                Boxing.boxBoolean(observableArrayList2.addAll(actor_list2));
            }
            if (this.this$0.g.isEmpty() && this.$isRefresh) {
                this.this$0.f2261h.setValue(UIStatus.STATE_EMPTY_DATA);
            } else {
                this.this$0.f2261h.setValue(UIStatus.STATE_HIDE_LOADING);
            }
            if (!this.this$0.g.isEmpty()) {
                MyFollowedActorData myFollowedActorData3 = this.$ret.data;
                myFollowedActorData3.getClass();
                int total_page = myFollowedActorData3.getTotal_page();
                int i2 = this.$page;
                a aVar2 = this.this$0;
                if (total_page <= i2) {
                    if (!(CollectionsKt.V(aVar2.g) instanceof o57)) {
                        this.this$0.g.add(new o57(null, 3));
                    }
                    this.this$0.f2262i.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                } else {
                    aVar2.f2262i.setValue(UIStatus.STATE_ENABLE_LOADMORE);
                }
            }
            this.this$0.l = false;
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyFollowedActorViewModel$getNetData$2(boolean z, a aVar, Continuation<? super MyFollowedActorViewModel$getNetData$2> continuation) {
        super(2, continuation);
        this.$isRefresh = z;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MyFollowedActorViewModel$getNetData$2(this.$isRefresh, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MyFollowedActorViewModel$getNetData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006d, code lost:
    
        if (defpackage.ki1.S(r11, r4, r10) == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            r10 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L24
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r10 = r10.L$0
            com.newleaf.app.android.victor.base.BaseResp r10 = (com.newleaf.app.android.victor.base.BaseResp) r10
            kotlin.b.b(r11)
            goto L70
        L17:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r10)
            return r2
        L1d:
            int r1 = r10.I$0
            kotlin.b.b(r11)
        L22:
            r8 = r1
            goto L46
        L24:
            kotlin.b.b(r11)
            boolean r11 = r10.$isRefresh
            if (r11 == 0) goto L2d
            r1 = r4
            goto L33
        L2d:
            com.newleaf.app.android.victor.profile.actor.a r11 = r10.this$0
            int r11 = r11.k
            int r11 = r11 + r4
            r1 = r11
        L33:
            n3b r11 = defpackage.qp.c()
            com.newleaf.app.android.victor.profile.actor.a r5 = r10.this$0
            int r5 = r5.j
            r10.I$0 = r1
            r10.label = r4
            java.lang.Object r11 = r11.a0(r1, r5, r10)
            if (r11 != r0) goto L22
            goto L6f
        L46:
            r7 = r11
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            if (r7 == 0) goto L73
            boolean r11 = r7.isResponceOk()
            if (r11 == 0) goto L73
            pa2 r11 = defpackage.ow2.a
            yg4 r11 = defpackage.b46.a
            com.newleaf.app.android.victor.profile.actor.MyFollowedActorViewModel$getNetData$2$1 r4 = new com.newleaf.app.android.victor.profile.actor.MyFollowedActorViewModel$getNetData$2$1
            boolean r5 = r10.$isRefresh
            com.newleaf.app.android.victor.profile.actor.a r6 = r10.this$0
            r9 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r10.L$0 = r1
            r10.I$0 = r8
            r10.label = r3
            java.lang.Object r10 = defpackage.ki1.S(r11, r4, r10)
            if (r10 != r0) goto L70
        L6f:
            return r0
        L70:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        L73:
            java.lang.String r10 = "data is empty"
            r11 = 4
            java.lang.String r0 = "-5"
            defpackage.gx8.f(r11, r0, r10)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.actor.MyFollowedActorViewModel$getNetData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
