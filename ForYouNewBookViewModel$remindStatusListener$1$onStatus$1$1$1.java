package com.newleaf.app.android.victor.hall.foryou.viewmodel;

import defpackage.rf0;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouNewBookViewModel$remindStatusListener$1$onStatus$1$1$1", f = "ForYouNewBookViewModel.kt", i = {0, 1}, l = {159, 161}, m = "invokeSuspend", n = {"couponStatus", "couponStatus"}, nl = {161, 162}, s = {"I$0", "I$0"}, v = 2)
final class ForYouNewBookViewModel$remindStatusListener$1$onStatus$1$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ rf0 $data;
    final /* synthetic */ int $index;
    int I$0;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForYouNewBookViewModel$remindStatusListener$1$onStatus$1$1$1(rf0 rf0Var, d dVar, int i2, Continuation<? super ForYouNewBookViewModel$remindStatusListener$1$onStatus$1$1$1> continuation) {
        super(2, continuation);
        this.$data = rf0Var;
        this.this$0 = dVar;
        this.$index = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForYouNewBookViewModel$remindStatusListener$1$onStatus$1$1$1(this.$data, this.this$0, this.$index, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ForYouNewBookViewModel$remindStatusListener$1$onStatus$1$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if (r6.emit(r3, r5) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.b.b(r6)
            goto L5a
        L12:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r5)
            r5 = 0
            return r5
        L19:
            int r1 = r5.I$0
            kotlin.b.b(r6)
            goto L45
        L1f:
            kotlin.b.b(r6)
            rf0 r6 = r5.$data
            pf0 r6 = (defpackage.pf0) r6
            com.newleaf.app.android.victor.hall.bean.HallBookBean r6 = r6.a
            int r1 = r6.getGet_coupon_status()
            if (r1 == r2) goto L32
            r6 = 3
            if (r1 == r6) goto L32
            goto L45
        L32:
            com.newleaf.app.android.victor.hall.foryou.viewmodel.d r6 = r5.this$0
            kotlinx.coroutines.flow.b0 r6 = r6.E
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            r5.I$0 = r1
            r5.label = r3
            java.lang.Object r6 = r6.emit(r4, r5)
            if (r6 != r0) goto L45
            goto L59
        L45:
            com.newleaf.app.android.victor.hall.foryou.viewmodel.d r6 = r5.this$0
            kotlinx.coroutines.flow.b0 r6 = r6.A
            int r3 = r5.$index
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            r5.I$0 = r1
            r5.label = r2
            java.lang.Object r5 = r6.emit(r3, r5)
            if (r5 != r0) goto L5a
        L59:
            return r0
        L5a:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouNewBookViewModel$remindStatusListener$1$onStatus$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
