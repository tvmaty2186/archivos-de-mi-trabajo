package com.newleaf.app.android.victor.hall.discover.viewmodel;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.viewmodel.PlayingDetailViewModel$getData$2", f = "PlayingDetailViewModel.kt", i = {2, 2}, l = {126, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 336}, m = "invokeSuspend", n = {"resp", "$i$f$runOnMain"}, nl = {Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 339}, s = {"L$0", "I$0"}, v = 2)
final class PlayingDetailViewModel$getData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ k this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayingDetailViewModel$getData$2(k kVar, boolean z, Continuation<? super PlayingDetailViewModel$getData$2> continuation) {
        super(2, continuation);
        this.this$0 = kVar;
        this.$isRefresh = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayingDetailViewModel$getData$2(this.this$0, this.$isRefresh, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayingDetailViewModel$getData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
    
        if (r13 == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007e, code lost:
    
        if (r13 == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009e, code lost:
    
        if (defpackage.ki1.S(r5, r6, r11) == r0) goto L31;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 0
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L2b
            if (r1 == r6) goto L27
            if (r1 == r5) goto L22
            if (r1 != r4) goto L1c
            java.lang.Object r12 = r12.L$0
            com.newleaf.app.android.victor.base.BaseResp r12 = (com.newleaf.app.android.victor.base.BaseResp) r12
            kotlin.b.b(r13)
            goto La1
        L1c:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r12)
            return r2
        L22:
            kotlin.b.b(r13)
            r11 = r12
            goto L81
        L27:
            kotlin.b.b(r13)
            goto L59
        L2b:
            kotlin.b.b(r13)
            com.newleaf.app.android.victor.hall.discover.viewmodel.k r13 = r12.this$0
            sp4 r13 = r13.l
            r13.getClass()
            int r13 = r13.getBook_type()
            java.lang.String r1 = ""
            if (r13 != r5) goto L5d
            n3b r13 = defpackage.qp.c()
            com.newleaf.app.android.victor.hall.discover.viewmodel.k r5 = r12.this$0
            sp4 r5 = r5.l
            r5.getClass()
            java.lang.String r5 = r5.getBookId()
            if (r5 != 0) goto L4f
            goto L50
        L4f:
            r1 = r5
        L50:
            r12.label = r6
            java.lang.Object r13 = r13.n(r1, r3, r6, r12)
            if (r13 != r0) goto L59
            goto La0
        L59:
            com.newleaf.app.android.victor.base.BaseResp r13 = (com.newleaf.app.android.victor.base.BaseResp) r13
            r11 = r12
            goto L83
        L5d:
            r13 = r5
            n3b r5 = defpackage.qp.c()
            r5.getClass()
            com.newleaf.app.android.victor.hall.discover.viewmodel.k r6 = r12.this$0
            sp4 r6 = r6.l
            r6.getClass()
            java.lang.String r6 = r6.getBookId()
            if (r6 != 0) goto L73
            r6 = r1
        L73:
            r12.label = r13
            r7 = 0
            r8 = 1
            r9 = 0
            r10 = 0
            r11 = r12
            java.lang.Object r13 = r5.Y(r6, r7, r8, r9, r10, r11)
            if (r13 != r0) goto L81
            goto La0
        L81:
            com.newleaf.app.android.victor.base.BaseResp r13 = (com.newleaf.app.android.victor.base.BaseResp) r13
        L83:
            com.newleaf.app.android.victor.hall.discover.viewmodel.k r12 = r11.this$0
            boolean r1 = r11.$isRefresh
            pa2 r5 = defpackage.ow2.a
            yg4 r5 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.discover.viewmodel.PlayingDetailViewModel$getData$2$invokeSuspend$$inlined$runOnMain$1 r6 = new com.newleaf.app.android.victor.hall.discover.viewmodel.PlayingDetailViewModel$getData$2$invokeSuspend$$inlined$runOnMain$1
            r6.<init>(r2, r12, r13, r1)
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r11.L$0 = r12
            r11.I$0 = r3
            r11.label = r4
            java.lang.Object r12 = defpackage.ki1.S(r5, r6, r11)
            if (r12 != r0) goto La1
        La0:
            return r0
        La1:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.viewmodel.PlayingDetailViewModel$getData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
