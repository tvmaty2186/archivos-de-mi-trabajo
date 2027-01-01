package com.newleaf.app.android.victor.hall.ranking;

import com.bytedance.sdk.openadsdk.TTAdConstant;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.ranking.FilterRankingBookViewModel$getNetData$2", f = "FilterRankingBookViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {87, TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173}, m = "invokeSuspend", n = {"sessionId", "page", "bsId", "rankRule", "rankPeriod", "sessionId", "ret", "page", "bsId", "rankRule", "rankPeriod", "$i$f$runOnMain"}, nl = {98, 176}, s = {"L$0", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = 2)
final class FilterRankingBookViewModel$getNetData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterRankingBookViewModel$getNetData$2(boolean z, b bVar, Continuation<? super FilterRankingBookViewModel$getNetData$2> continuation) {
        super(2, continuation);
        this.$isRefresh = z;
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FilterRankingBookViewModel$getNetData$2(this.$isRefresh, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((FilterRankingBookViewModel$getNetData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e4, code lost:
    
        if (defpackage.ki1.S(r8, r11, r16) == r10) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.ranking.FilterRankingBookViewModel$getNetData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
