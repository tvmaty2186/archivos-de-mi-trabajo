package com.newleaf.app.android.victor.profile.ugcPlayList.select;

import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesViewModel$loadHistoryData$2", f = "UgcSelectSeriesViewModel.kt", i = {1, 1}, l = {73, 158}, m = "invokeSuspend", n = {"resp", "$i$f$runOnMain"}, nl = {79, 161}, s = {"L$0", "I$0"}, v = 2)
final class UgcSelectSeriesViewModel$loadHistoryData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UgcSelectSeriesViewModel$loadHistoryData$2(boolean z, b bVar, Continuation<? super UgcSelectSeriesViewModel$loadHistoryData$2> continuation) {
        super(2, continuation);
        this.$isRefresh = z;
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UgcSelectSeriesViewModel$loadHistoryData$2(this.$isRefresh, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((UgcSelectSeriesViewModel$loadHistoryData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        if (defpackage.ki1.S(r4, r5, r9) == r0) goto L22;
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
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r10 = r10.L$0
            com.newleaf.app.android.victor.base.BaseResp r10 = (com.newleaf.app.android.victor.base.BaseResp) r10
            kotlin.b.b(r11)
            goto L6f
        L17:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r10)
            return r2
        L1d:
            kotlin.b.b(r11)
            r9 = r10
            goto L48
        L22:
            kotlin.b.b(r11)
            r11 = r4
            n3b r4 = defpackage.qp.c()
            boolean r1 = r10.$isRefresh
            if (r1 == 0) goto L32
            java.lang.String r1 = ""
        L30:
            r6 = r1
            goto L37
        L32:
            com.newleaf.app.android.victor.profile.ugcPlayList.select.b r1 = r10.this$0
            java.lang.String r1 = r1.k
            goto L30
        L37:
            com.newleaf.app.android.victor.profile.ugcPlayList.select.b r1 = r10.this$0
            java.lang.String r8 = r1.m
            r10.label = r11
            r5 = 24
            r7 = 1
            r9 = r10
            java.lang.Object r11 = r4.H(r5, r6, r7, r8, r9)
            if (r11 != r0) goto L48
            goto L6e
        L48:
            com.newleaf.app.android.victor.base.BaseResp r11 = (com.newleaf.app.android.victor.base.BaseResp) r11
            boolean r10 = r11.isResponceOk()
            if (r10 == 0) goto L72
            com.newleaf.app.android.victor.profile.ugcPlayList.select.b r10 = r9.this$0
            boolean r1 = r9.$isRefresh
            pa2 r4 = defpackage.ow2.a
            yg4 r4 = defpackage.b46.a
            com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesViewModel$loadHistoryData$2$invokeSuspend$$inlined$runOnMain$1 r5 = new com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesViewModel$loadHistoryData$2$invokeSuspend$$inlined$runOnMain$1
            r5.<init>(r2, r11, r10, r1)
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r9.L$0 = r10
            r10 = 0
            r9.I$0 = r10
            r9.label = r3
            java.lang.Object r10 = defpackage.ki1.S(r4, r5, r9)
            if (r10 != r0) goto L6f
        L6e:
            return r0
        L6f:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        L72:
            com.newleaf.app.android.victor.net.exception.ErrException r0 = new com.newleaf.app.android.victor.net.exception.ErrException
            int r10 = r11.code
            java.lang.String r1 = java.lang.String.valueOf(r10)
            java.lang.String r2 = r11.msg
            r4 = 4
            r5 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesViewModel$loadHistoryData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
