package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$initData$2", f = "DiscoverFirstChannelViewModel.kt", i = {1, 1}, l = {239, TTAdConstant.DEEPLINK_UNAVAILABLE_CODE}, m = "invokeSuspend", n = {"discoverData", "$i$f$runOnMain"}, nl = {PsExtractor.VIDEO_STREAM_MASK, TTAdConstant.LANDING_PAGE_TYPE_CODE}, s = {"L$0", "I$0"}, v = 2)
final class DiscoverFirstChannelViewModel$initData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $generation;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverFirstChannelViewModel$initData$2(int i2, e eVar, Continuation<? super DiscoverFirstChannelViewModel$initData$2> continuation) {
        super(2, continuation);
        this.$generation = i2;
        this.this$0 = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverFirstChannelViewModel$initData$2(this.$generation, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverFirstChannelViewModel$initData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
    
        if (defpackage.ki1.S(r5, r6, r7) == r0) goto L15;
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
            com.newleaf.app.android.victor.hall.bean.HallResponse r7 = (com.newleaf.app.android.victor.hall.bean.HallResponse) r7
            kotlin.b.b(r8)
            goto L50
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L1d:
            kotlin.b.b(r8)
            goto L2f
        L21:
            kotlin.b.b(r8)
            com.newleaf.app.android.victor.hall.discover.viewmodel.a r8 = defpackage.ip2.a
            r7.label = r4
            java.lang.Object r8 = r8.g(r7)
            if (r8 != r0) goto L2f
            goto L4f
        L2f:
            com.newleaf.app.android.victor.hall.bean.HallResponse r8 = (com.newleaf.app.android.victor.hall.bean.HallResponse) r8
            int r1 = r7.$generation
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e r4 = r7.this$0
            pa2 r5 = defpackage.ow2.a
            yg4 r5 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$initData$2$invokeSuspend$$inlined$runOnMain$1 r6 = new com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$initData$2$invokeSuspend$$inlined$runOnMain$1
            r6.<init>(r2, r1, r4, r8)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r8 = 0
            r7.I$0 = r8
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r5, r6, r7)
            if (r7 != r0) goto L50
        L4f:
            return r0
        L50:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFirstChannelViewModel$initData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
