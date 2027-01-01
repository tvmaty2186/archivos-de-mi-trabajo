package com.newleaf.app.android.victor.hall.category;

import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ws1;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.category.CategoryViewModel$refreshData$requestBlock$1", f = "CategoryViewModel.kt", i = {1, 2, 2, 2, 3, 3, 4, 4, 5, 5}, l = {Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, EventTypeExtended.EVENT_TYPE_EXTENDED_MIDPOINT_VALUE, 241, 246, 250}, m = "invokeSuspend", n = {TJAdUnitConstants.String.BEACON_PARAMS, TJAdUnitConstants.String.BEACON_PARAMS, "pageData", "$i$f$runOnMain", TJAdUnitConstants.String.BEACON_PARAMS, "pageData", TJAdUnitConstants.String.BEACON_PARAMS, "pageData", TJAdUnitConstants.String.BEACON_PARAMS, "pageData"}, nl = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 224, EventTypeExtended.EVENT_TYPE_EXTENDED_MUTE_VALUE, 246, 250, 252}, s = {"L$0", "L$0", "L$1", "I$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 2)
final class CategoryViewModel$refreshData$requestBlock$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isClick;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryViewModel$refreshData$requestBlock$1(b bVar, boolean z, Continuation<? super CategoryViewModel$refreshData$requestBlock$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$isClick = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CategoryViewModel$refreshData$requestBlock$1(this.this$0, this.$isClick, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CategoryViewModel$refreshData$requestBlock$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0057  */
    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:24:0x006f A[PHI: r8
      0x006f: PHI (r8v8 l21) = (r8v7 l21), (r8v11 l21) binds: [B:22:0x006b, B:8:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    /* JADX WARN: Code duplicated, block: B:30:0x0092  */
    /* JADX WARN: Code duplicated, block: B:32:0x0096  */
    /* JADX WARN: Code duplicated, block: B:35:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:51:0x0110  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f5, code lost:
    
        if (r8 == r0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x010d, code lost:
    
        if (com.newleaf.app.android.victor.hall.category.b.k(r2, false, r8, r7) == r0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0126, code lost:
    
        if (com.newleaf.app.android.victor.hall.category.b.k(r2, r3, r8, r7) == r0) goto L53;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.category.CategoryViewModel$refreshData$requestBlock$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
