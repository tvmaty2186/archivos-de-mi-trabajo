package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.hall.bean.HallCheckDialogBean;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.n3b;
import defpackage.s2b;
import defpackage.ws1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$checkHallDialog$1", f = "DiscoverFirstChannelViewModel.kt", i = {1, 1, 1, 1, 2, 2, 2, 2}, l = {376, TTAdConstant.DEEPLINK_UNAVAILABLE_CODE, TTAdConstant.DOWNLOAD_APP_INFO_CODE}, m = "invokeSuspend", n = {"resp", "$completion$iv", "$i$a$-let-DiscoverFirstChannelViewModel$checkHallDialog$1$2", "$i$f$runOnMain", "resp", "$completion$iv", "$i$a$-let-DiscoverFirstChannelViewModel$checkHallDialog$1$2", "$i$f$runOnMain"}, nl = {384, TTAdConstant.LANDING_PAGE_TYPE_CODE, TTAdConstant.IMAGE_LIST_SIZE_CODE}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"}, v = 2)
final class DiscoverFirstChannelViewModel$checkHallDialog$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isBundleFlow;
    final /* synthetic */ int $isDisable;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ e this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$checkHallDialog$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/hall/bean/HallCheckDialogBean;", "<anonymous>", "(Lws1;)Lcom/newleaf/app/android/victor/base/BaseResp;"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$checkHallDialog$1$1", f = "DiscoverFirstChannelViewModel.kt", i = {}, l = {378}, m = "invokeSuspend", n = {}, nl = {383}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super BaseResp<HallCheckDialogBean>>, Object> {
        final /* synthetic */ boolean $isBundleFlow;
        final /* synthetic */ int $isDisable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i2, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isDisable = i2;
            this.$isBundleFlow = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$isDisable, this.$isBundleFlow, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super BaseResp<HallCheckDialogBean>> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    kotlin.b.b(obj);
                    return obj;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            Object objN = ji1.n(n3b.class);
            objN.getClass();
            n3b n3bVar = (n3b) objN;
            int i3 = this.$isDisable;
            com.newleaf.app.android.victor.manager.c cVar = com.newleaf.app.android.victor.manager.c.a;
            Lazy lazy = s2b.a;
            int i4 = (s2b.e(1) >= com.newleaf.app.android.victor.manager.c.c(1) || com.newleaf.app.android.victor.manager.c.f2142h.getValue() != null) ? 1 : 0;
            String str = this.$isBundleFlow ? "" : com.newleaf.app.android.victor.fcm.b.g;
            this.label = 1;
            Object objY1 = n3bVar.Y1("", i3, 4, i4, str, this);
            return objY1 == coroutine_suspended ? coroutine_suspended : objY1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverFirstChannelViewModel$checkHallDialog$1(int i2, boolean z, e eVar, Continuation<? super DiscoverFirstChannelViewModel$checkHallDialog$1> continuation) {
        super(2, continuation);
        this.$isDisable = i2;
        this.$isBundleFlow = z;
        this.this$0 = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverFirstChannelViewModel$checkHallDialog$1(this.$isDisable, this.$isBundleFlow, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverFirstChannelViewModel$checkHallDialog$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
    
        if (defpackage.ki1.S(r2, r4, r7) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x008a, code lost:
    
        if (defpackage.ki1.S(r3, r4, r7) == r0) goto L22;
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
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L29
            if (r1 == r4) goto L25
            if (r1 == r3) goto L19
            if (r1 != r2) goto L13
            goto L19
        L13:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r5
        L19:
            java.lang.Object r0 = r7.L$1
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$checkHallDialog$1 r0 = (com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$checkHallDialog$1) r0
            java.lang.Object r7 = r7.L$0
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            kotlin.b.b(r8)
            goto L8d
        L25:
            kotlin.b.b(r8)
            goto L3e
        L29:
            kotlin.b.b(r8)
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$checkHallDialog$1$1 r8 = new com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$checkHallDialog$1$1
            int r1 = r7.$isDisable
            boolean r6 = r7.$isBundleFlow
            r8.<init>(r1, r6, r5)
            r7.label = r4
            java.lang.Object r8 = com.newleaf.app.android.victor.util.b.d(r8, r7)
            if (r8 != r0) goto L3e
            goto L8c
        L3e:
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e r1 = r7.this$0
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            boolean r4 = r8.isResponceOk()
            r6 = 0
            if (r4 == 0) goto L6b
            pa2 r2 = defpackage.ow2.a
            yg4 r2 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$checkHallDialog$1$invokeSuspend$lambda$0$$inlined$runOnMain$1 r4 = new com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$checkHallDialog$1$invokeSuspend$lambda$0$$inlined$runOnMain$1
            r4.<init>(r5, r1, r8)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r7.L$1 = r8
            r7.I$0 = r6
            r7.I$1 = r6
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r2, r4, r7)
            if (r7 != r0) goto L8d
            goto L8c
        L6b:
            pa2 r3 = defpackage.ow2.a
            yg4 r3 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$checkHallDialog$1$invokeSuspend$lambda$0$$inlined$runOnMain$2 r4 = new com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$checkHallDialog$1$invokeSuspend$lambda$0$$inlined$runOnMain$2
            r4.<init>(r5, r1)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r7.L$1 = r8
            r7.I$0 = r6
            r7.I$1 = r6
            r7.label = r2
            java.lang.Object r7 = defpackage.ki1.S(r3, r4, r7)
            if (r7 != r0) goto L8d
        L8c:
            return r0
        L8d:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$checkHallDialog$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
