package com.newleaf.app.android.victor.interackPlayer.fragment.adapter;

import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import defpackage.b35;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.fragment.adapter.InteractVideoAdapter$clickLike$2", f = "InteractVideoAdapter.kt", i = {}, l = {683, 686}, m = "invokeSuspend", n = {}, nl = {685, 681}, s = {}, v = 2)
final class InteractVideoAdapter$clickLike$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isLike;
    final /* synthetic */ BaseEpisodeEntity $item;
    int label;
    final /* synthetic */ b35 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractVideoAdapter$clickLike$2(boolean z, BaseEpisodeEntity baseEpisodeEntity, b35 b35Var, Continuation<? super InteractVideoAdapter$clickLike$2> continuation) {
        super(2, continuation);
        this.$isLike = z;
        this.$item = baseEpisodeEntity;
        this.this$0 = b35Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InteractVideoAdapter$clickLike$2(this.$isLike, this.$item, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((InteractVideoAdapter$clickLike$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
    
        if (r12 == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0065, code lost:
    
        if (r12 == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.interackPlayer.fragment.adapter.InteractVideoAdapter$clickLike$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
