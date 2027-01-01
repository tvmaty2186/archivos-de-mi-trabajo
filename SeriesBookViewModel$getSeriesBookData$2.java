package com.newleaf.app.android.victor.hall.series;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.series.SeriesBookViewModel$getSeriesBookData$2", f = "SeriesBookViewModel.kt", i = {0, 1, 1, 1}, l = {84, 359}, m = "invokeSuspend", n = {"page", "ret", "page", "$i$f$runOnMain"}, nl = {TsExtractor.TS_STREAM_TYPE_DVBSUBS, 362}, s = {"I$0", "L$0", "I$0", "I$1"}, v = 2)
final class SeriesBookViewModel$getSeriesBookData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    int I$0;
    int I$1;
    Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesBookViewModel$getSeriesBookData$2(c cVar, boolean z, Continuation<? super SeriesBookViewModel$getSeriesBookData$2> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$isRefresh = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SeriesBookViewModel$getSeriesBookData$2(this.this$0, this.$isRefresh, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SeriesBookViewModel$getSeriesBookData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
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
            goto L7d
        L17:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r10)
            return r2
        L1d:
            int r1 = r10.I$0
            kotlin.b.b(r11)
        L22:
            r9 = r1
            goto L52
        L24:
            kotlin.b.b(r11)
            com.newleaf.app.android.victor.hall.series.c r11 = r10.this$0
            java.lang.String r11 = r11.p
            int r11 = r11.length()
            if (r11 == 0) goto L8d
            boolean r11 = r10.$isRefresh
            if (r11 == 0) goto L37
            r1 = r4
            goto L3d
        L37:
            com.newleaf.app.android.victor.hall.series.c r11 = r10.this$0
            int r11 = r11.u
            int r11 = r11 + r4
            r1 = r11
        L3d:
            n3b r11 = defpackage.qp.c()
            com.newleaf.app.android.victor.hall.series.c r2 = r10.this$0
            java.lang.String r5 = r2.p
            int r2 = r2.r
            r10.I$0 = r1
            r10.label = r4
            java.lang.Object r11 = r11.Y0(r5, r1, r2, r10)
            if (r11 != r0) goto L22
            goto L7c
        L52:
            r6 = r11
            com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
            boolean r11 = r6.isResponceOk()
            if (r11 == 0) goto L80
            boolean r7 = r10.$isRefresh
            com.newleaf.app.android.victor.hall.series.c r8 = r10.this$0
            pa2 r11 = defpackage.ow2.a
            yg4 r11 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.series.SeriesBookViewModel$getSeriesBookData$2$invokeSuspend$$inlined$runOnMain$1 r4 = new com.newleaf.app.android.victor.hall.series.SeriesBookViewModel$getSeriesBookData$2$invokeSuspend$$inlined$runOnMain$1
            r5 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r10.L$0 = r1
            r10.I$0 = r9
            r1 = 0
            r10.I$1 = r1
            r10.label = r3
            java.lang.Object r10 = defpackage.ki1.S(r11, r4, r10)
            if (r10 != r0) goto L7d
        L7c:
            return r0
        L7d:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        L80:
            com.newleaf.app.android.victor.net.exception.ErrException r0 = new com.newleaf.app.android.victor.net.exception.ErrException
            java.lang.String r2 = r6.msg
            r4 = 4
            r5 = 0
            java.lang.String r1 = "-5"
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
        L8d:
            java.lang.String r10 = "seriesId is empty"
            r11 = 4
            java.lang.String r0 = "-5"
            defpackage.gx8.f(r11, r0, r10)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.series.SeriesBookViewModel$getSeriesBookData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
