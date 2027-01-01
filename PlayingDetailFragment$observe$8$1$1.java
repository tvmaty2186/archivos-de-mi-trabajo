package com.newleaf.app.android.victor.hall;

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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.PlayingDetailFragment$observe$8$1$1", f = "PlayingDetailFragment.kt", i = {1, 1, 1, 1, 1, 1, 1}, l = {241, 788}, m = "invokeSuspend", n = {"$this$withResumed$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, nl = {242, 789}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "Z$0"}, v = 2)
final class PlayingDetailFragment$observe$8$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    final /* synthetic */ PlayingDetailFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayingDetailFragment$observe$8$1$1(PlayingDetailFragment playingDetailFragment, Continuation<? super PlayingDetailFragment$observe$8$1$1> continuation) {
        super(2, continuation);
        this.this$0 = playingDetailFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayingDetailFragment$observe$8$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayingDetailFragment$observe$8$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007b  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a6, code lost:
    
        if (defpackage.lb0.d0(r5, r6, r7, r8, r9, r11) == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2e
            if (r1 == r4) goto L2a
            if (r1 != r3) goto L24
            java.lang.Object r0 = r11.L$3
            yg4 r0 = (defpackage.yg4) r0
            java.lang.Object r0 = r11.L$2
            androidx.lifecycle.Lifecycle$State r0 = (androidx.lifecycle.Lifecycle$State) r0
            java.lang.Object r0 = r11.L$1
            qr5 r0 = (defpackage.qr5) r0
            java.lang.Object r11 = r11.L$0
            qr5 r11 = (defpackage.qr5) r11
            kotlin.b.b(r12)
            goto La9
        L24:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r11)
            return r2
        L2a:
            kotlin.b.b(r12)
            goto L3c
        L2e:
            kotlin.b.b(r12)
            r11.label = r4
            r5 = 100
            java.lang.Object r12 = defpackage.l8c.e(r5, r11)
            if (r12 != r0) goto L3c
            goto La8
        L3c:
            com.newleaf.app.android.victor.hall.PlayingDetailFragment r12 = r11.this$0
            qr5 r5 = r12.getLifecycle()
            r5.getClass()
            com.newleaf.app.android.victor.hall.PlayingDetailFragment r12 = r11.this$0
            androidx.lifecycle.Lifecycle$State r6 = androidx.lifecycle.Lifecycle$State.RESUMED
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            yg4 r8 = r1.e
            kotlin.coroutines.CoroutineContext r1 = r11.getContext()
            boolean r7 = r8.s(r1)
            if (r7 != 0) goto L7b
            androidx.lifecycle.Lifecycle$State r1 = r5.b()
            androidx.lifecycle.Lifecycle$State r9 = androidx.lifecycle.Lifecycle$State.DESTROYED
            if (r1 == r9) goto L77
            androidx.lifecycle.Lifecycle$State r1 = r5.b()
            int r1 = r1.compareTo(r6)
            if (r1 < 0) goto L7b
            com.newleaf.app.android.victor.base.mvvm.a r11 = r12.l()
            com.newleaf.app.android.victor.hall.discover.viewmodel.k r11 = (com.newleaf.app.android.victor.hall.discover.viewmodel.k) r11
            r11.k(r4)
            kotlin.Unit r11 = kotlin.Unit.a
            goto La9
        L77:
            defpackage.kd4.a()
            return r2
        L7b:
            com.newleaf.app.android.victor.hall.PlayingDetailFragment$observe$8$1$1$invokeSuspend$$inlined$withResumed$1 r9 = new com.newleaf.app.android.victor.hall.PlayingDetailFragment$observe$8$1$1$invokeSuspend$$inlined$withResumed$1
            r9.<init>()
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r11.L$0 = r12
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r11.L$1 = r12
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r11.L$2 = r12
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r11.L$3 = r12
            r12 = 0
            r11.I$0 = r12
            r11.I$1 = r12
            r11.Z$0 = r7
            r11.label = r3
            r10 = r11
            java.lang.Object r11 = defpackage.lb0.d0(r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto La9
        La8:
            return r0
        La9:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.PlayingDetailFragment$observe$8$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
