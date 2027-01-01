package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xj6;
import defpackage.xla;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$scheduleDurationCardExpiredRefresh$refreshJob$1", f = "PlayerViewModel.kt", i = {0}, l = {1838}, m = "invokeSuspend", n = {"$this$launch"}, nl = {1839}, s = {"L$0"}, v = 2)
final class PlayerViewModel$scheduleDurationCardExpiredRefresh$refreshJob$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$scheduleDurationCardExpiredRefresh$refreshJob$1(String str, h hVar, Continuation<? super PlayerViewModel$scheduleDurationCardExpiredRefresh$refreshJob$1> continuation) {
        super(2, continuation);
        this.$bookId = str;
        this.this$0 = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayerViewModel$scheduleDurationCardExpiredRefresh$refreshJob$1 playerViewModel$scheduleDurationCardExpiredRefresh$refreshJob$1 = new PlayerViewModel$scheduleDurationCardExpiredRefresh$refreshJob$1(this.$bookId, this.this$0, continuation);
        playerViewModel$scheduleDurationCardExpiredRefresh$refreshJob$1.L$0 = obj;
        return playerViewModel$scheduleDurationCardExpiredRefresh$refreshJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$scheduleDurationCardExpiredRefresh$refreshJob$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        xj6 xj6Var = xj6.f4567h;
        ws1 ws1Var = (ws1) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                this.L$0 = ws1Var;
                this.label = 1;
                if (l8c.e(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            if (this.$bookId.length() != 0) {
                PlayletEntity playletEntity = this.this$0.E;
                if (Intrinsics.b(playletEntity != null ? playletEntity.getBook_id() : null, this.$bookId)) {
                    this.this$0.E0(this.$bookId);
                    xla.a(this.this$0.z0).remove(ws1Var.getB().get(xj6Var));
                    return Unit.a;
                }
            }
            h hVar = this.this$0;
            Unit unit = Unit.a;
            xla.a(hVar.z0).remove(ws1Var.getB().get(xj6Var));
            return unit;
        } catch (Throwable th) {
            xla.a(this.this$0.z0).remove(ws1Var.getB().get(xj6Var));
            throw th;
        }
    }
}
