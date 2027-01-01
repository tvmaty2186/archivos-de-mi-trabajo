package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.hall.bean.HallChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getSeriesShelfPage$2", f = "DiscoverContentViewModel.kt", i = {1, 1, 2, 2, 2, 2}, l = {565, 1052, 1056}, m = "invokeSuspend", n = {"resp", "$i$f$runOnMain", "resp", "data", "newList", "$i$f$runOnMain"}, nl = {575, 1055, 1059}, s = {"L$0", "I$0", "L$0", "L$1", "L$2", "I$0"}, v = 2)
final class DiscoverContentViewModel$getSeriesShelfPage$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallResponse $firstPage;
    final /* synthetic */ HallChannelDetail $firstTab;
    final /* synthetic */ int $nextPage;
    final /* synthetic */ HallResponse $previous;
    final /* synthetic */ long $requestVersion;
    final /* synthetic */ HallSecondChannelDetail $secondTab;
    final /* synthetic */ String $sessionId;
    final /* synthetic */ int $startPosition;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverContentViewModel$getSeriesShelfPage$2(HallChannelDetail hallChannelDetail, c cVar, HallSecondChannelDetail hallSecondChannelDetail, HallResponse hallResponse, int i2, HallResponse hallResponse2, String str, int i3, long j, Continuation<? super DiscoverContentViewModel$getSeriesShelfPage$2> continuation) {
        super(2, continuation);
        this.$firstTab = hallChannelDetail;
        this.this$0 = cVar;
        this.$secondTab = hallSecondChannelDetail;
        this.$firstPage = hallResponse;
        this.$nextPage = i2;
        this.$previous = hallResponse2;
        this.$sessionId = str;
        this.$startPosition = i3;
        this.$requestVersion = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverContentViewModel$getSeriesShelfPage$2(this.$firstTab, this.this$0, this.$secondTab, this.$firstPage, this.$nextPage, this.$previous, this.$sessionId, this.$startPosition, this.$requestVersion, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverContentViewModel$getSeriesShelfPage$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        if (defpackage.ki1.S(r5, r6, r25) == r12) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0132, code lost:
    
        if (defpackage.ki1.S(r6, r17, r25) == r12) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) throws com.newleaf.app.android.victor.net.exception.ErrException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getSeriesShelfPage$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
