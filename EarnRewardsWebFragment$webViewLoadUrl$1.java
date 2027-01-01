package com.newleaf.app.android.victor.rewards;

import defpackage.ds5;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.rewards.EarnRewardsWebFragment$webViewLoadUrl$1", f = "EarnRewardsWebFragment.kt", i = {1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {180, 388, 399}, m = "invokeSuspend", n = {"url", "$this$withResumed$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv", "e", "$this$withResumed$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, nl = {182, 389, 400}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "Z$0"}, v = 2)
final class EarnRewardsWebFragment$webViewLoadUrl$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ds5 $owner;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    final /* synthetic */ EarnRewardsWebFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EarnRewardsWebFragment$webViewLoadUrl$1(EarnRewardsWebFragment earnRewardsWebFragment, ds5 ds5Var, Continuation<? super EarnRewardsWebFragment$webViewLoadUrl$1> continuation) {
        super(2, continuation);
        this.this$0 = earnRewardsWebFragment;
        this.$owner = ds5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EarnRewardsWebFragment$webViewLoadUrl$1(this.this$0, this.$owner, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EarnRewardsWebFragment$webViewLoadUrl$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00bb A[Catch: Exception -> 0x00f3, CancellationException -> 0x0179, TRY_ENTER, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x0179, blocks: (B:11:0x0046, B:14:0x0050, B:20:0x0063, B:21:0x006f, B:22:0x0073, B:24:0x007f, B:26:0x0087, B:28:0x0091, B:30:0x0097, B:32:0x00b1, B:31:0x00a3, B:33:0x00b5, B:34:0x00ba, B:35:0x00bb, B:37:0x00e7, B:17:0x0057), top: B:67:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:49:0x011c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0124  */
    /* JADX WARN: Code duplicated, block: B:53:0x012e  */
    /* JADX WARN: Code duplicated, block: B:54:0x013c  */
    /* JADX WARN: Code duplicated, block: B:55:0x013e  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00eb, code lost:
    
        if (defpackage.lb0.d0(r7, r8, r9, r10, r11, r13) == r1) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0173, code lost:
    
        if (defpackage.lb0.d0(r13, r3, r8, r5, r6, r7) == r1) goto L59;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.rewards.EarnRewardsWebFragment$webViewLoadUrl$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
