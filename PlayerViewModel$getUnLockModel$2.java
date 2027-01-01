package com.newleaf.app.android.victor.player.view;

import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$getUnLockModel$2", f = "PlayerViewModel.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {2874, 3946, 3950}, m = "invokeSuspend", n = {"isDisable", "isShowChristmasPopup", "recommendResp", "it", "$completion$iv", "isDisable", "isShowChristmasPopup", "curTime", "$i$a$-let-PlayerViewModel$getUnLockModel$2$4", "$i$f$runOnMain", "recommendResp", "isDisable", "isShowChristmasPopup", "$i$f$runOnMain"}, nl = {2872, 3949, 3953}, s = {"I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "J$0", "I$2", "I$3", "L$0", "I$0", "I$1", "I$2"}, v = 2)
final class PlayerViewModel$getUnLockModel$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ Function1<Throwable, Unit> $errorAction;
    final /* synthetic */ int $generation;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ Function0<Unit> $successAction;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PlayerViewModel$getUnLockModel$2(h hVar, String str, int i2, boolean z, Function0<Unit> function0, Function1<? super Throwable, Unit> function1, Continuation<? super PlayerViewModel$getUnLockModel$2> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$bookId = str;
        this.$generation = i2;
        this.$isRefresh = z;
        this.$successAction = function0;
        this.$errorAction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$getUnLockModel$2(this.this$0, this.$bookId, this.$generation, this.$isRefresh, this.$successAction, this.$errorAction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$getUnLockModel$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x01bb, code lost:
    
        if (defpackage.ki1.S(r5, r7, r12) == r0) goto L75;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 509
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.view.PlayerViewModel$getUnLockModel$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
