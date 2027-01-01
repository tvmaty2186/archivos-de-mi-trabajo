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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.category.CategoryViewModel$loadMoreData$requestBlock$1", f = "CategoryViewModel.kt", i = {1, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4}, l = {295, 296, Sdk.SDKError.Reason.MRAID_ERROR_VALUE, EventTypeExtended.EVENT_TYPE_EXTENDED_THIRD_QUARTILE_VALUE, 330}, m = "invokeSuspend", n = {TJAdUnitConstants.String.BEACON_PARAMS, TJAdUnitConstants.String.BEACON_PARAMS, "pageData", "page", TJAdUnitConstants.String.BEACON_PARAMS, "pageData", "resp", "items", "page", "$i$f$runOnMain", TJAdUnitConstants.String.BEACON_PARAMS, "pageData"}, nl = {296, 297, Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD_VALUE, EventTypeExtended.EVENT_TYPE_EXTENDED_UNMUTE_VALUE, 332}, s = {"L$0", "L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1"}, v = 2)
final class CategoryViewModel$loadMoreData$requestBlock$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryViewModel$loadMoreData$requestBlock$1(b bVar, Continuation<? super CategoryViewModel$loadMoreData$requestBlock$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CategoryViewModel$loadMoreData$requestBlock$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CategoryViewModel$loadMoreData$requestBlock$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:55:0x0150  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0145, code lost:
    
        if (defpackage.ki1.S(r5, r6, r17) == r11) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0166, code lost:
    
        if (com.newleaf.app.android.victor.hall.category.b.k(r0, false, r15, r17) == r11) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.category.CategoryViewModel$loadMoreData$requestBlock$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
