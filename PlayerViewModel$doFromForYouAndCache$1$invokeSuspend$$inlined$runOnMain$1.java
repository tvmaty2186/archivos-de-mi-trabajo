package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mr6;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$doFromForYouAndCache$1$invokeSuspend$$inlined$runOnMain$1", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class PlayerViewModel$doFromForYouAndCache$1$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $generation$inlined;
    final /* synthetic */ HallBookBean $hallBookBean$inlined;
    final /* synthetic */ boolean $isCurEntity$inlined;
    final /* synthetic */ long $playDuration$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$doFromForYouAndCache$1$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, h hVar, int i2, HallBookBean hallBookBean, boolean z, long j) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$generation$inlined = i2;
        this.$hallBookBean$inlined = hallBookBean;
        this.$isCurEntity$inlined = z;
        this.$playDuration$inlined = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayerViewModel$doFromForYouAndCache$1$invokeSuspend$$inlined$runOnMain$1 playerViewModel$doFromForYouAndCache$1$invokeSuspend$$inlined$runOnMain$1 = new PlayerViewModel$doFromForYouAndCache$1$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$generation$inlined, this.$hallBookBean$inlined, this.$isCurEntity$inlined, this.$playDuration$inlined);
        playerViewModel$doFromForYouAndCache$1$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return playerViewModel$doFromForYouAndCache$1$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$doFromForYouAndCache$1$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        h hVar = this.this$0;
        int i2 = this.$generation$inlined;
        String book_id = this.$hallBookBean$inlined.getBook_id();
        mr6 mr6Var = h.h2;
        if (!hVar.a0(i2, "forYouCache_apply", book_id)) {
            h.l(this.this$0, this.$hallBookBean$inlined, this.$isCurEntity$inlined, this.$playDuration$inlined);
        }
        return Unit.a;
    }
}
