package com.newleaf.app.android.victor.player.view;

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
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$reportHeartbeat$1", f = "PlayerViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {3282, 3943}, m = "invokeSuspend", n = {"$this$launch", "$this$tryCatch_u24default$iv", "it", "jsonObject", "showErrMsg$iv", "$i$f$tryCatch", "$i$a$-tryCatch$default-PlayerViewModel$reportHeartbeat$1$1", "$this$launch", "$this$tryCatch_u24default$iv", "it", "jsonObject", "resp", "$completion$iv", "showErrMsg$iv", "$i$f$tryCatch", "$i$a$-tryCatch$default-PlayerViewModel$reportHeartbeat$1$1", "rewardType", "rewardValue", "$i$f$runOnMain"}, nl = {3285, 3946}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5"}, v = 2)
final class PlayerViewModel$reportHeartbeat$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $heartbeatUserId;
    final /* synthetic */ long $playProgress;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$reportHeartbeat$1(h hVar, long j, long j2, Continuation<? super PlayerViewModel$reportHeartbeat$1> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$playProgress = j;
        this.$heartbeatUserId = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayerViewModel$reportHeartbeat$1 playerViewModel$reportHeartbeat$1 = new PlayerViewModel$reportHeartbeat$1(this.this$0, this.$playProgress, this.$heartbeatUserId, continuation);
        playerViewModel$reportHeartbeat$1.L$0 = obj;
        return playerViewModel$reportHeartbeat$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$reportHeartbeat$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x017f, code lost:
    
        if (defpackage.ki1.S(r11, r12, r20) == r8) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.view.PlayerViewModel$reportHeartbeat$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
