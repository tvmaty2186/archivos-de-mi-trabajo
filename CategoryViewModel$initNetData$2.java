package com.newleaf.app.android.victor.hall.category;

import com.tapjoy.TJAdUnitConstants;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.category.CategoryViewModel$initNetData$2", f = "CategoryViewModel.kt", i = {0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {104, EventTypeExtended.EVENT_TYPE_EXTENDED_PAUSE_VALUE, 186, EventTypeExtended.EVENT_TYPE_EXTENDED_EXPAND_VALUE}, m = "invokeSuspend", n = {"page", "resp", "categoryList", "groupList", "sortGroup", "sortList", "items", "page", "$i$f$runOnMain", "resp", "categoryList", "groupList", "sortGroup", "sortList", "items", "page", "resp", "categoryList", "groupList", "sortGroup", "sortList", "items", TJAdUnitConstants.String.BEACON_PARAMS, "page", "$i$f$runOnMain"}, nl = {113, EventTypeExtended.EVENT_TYPE_EXTENDED_FULLSCREEN_VALUE, 187, EventTypeExtended.EVENT_TYPE_EXTENDED_CLOSE_VALUE}, s = {"I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"}, v = 2)
final class CategoryViewModel$initNetData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $useCategoryV2;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryViewModel$initNetData$2(b bVar, boolean z, Continuation<? super CategoryViewModel$initNetData$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$useCategoryV2 = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CategoryViewModel$initNetData$2(this.this$0, this.$useCategoryV2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CategoryViewModel$initNetData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0265  */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0222, code lost:
    
        if (defpackage.ki1.S(r0, r9, r20) == r11) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x02b8, code lost:
    
        if (defpackage.ki1.S(r13, r3, r20) == r11) goto L80;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [int] */
    /* JADX WARN: Type inference failed for: r9v16 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 714
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.category.CategoryViewModel$initNetData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
