package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.player.bean.HdExperience;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$getHdExperienceReport$2$invokeSuspend$$inlined$runOnMain$1", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class PlayerViewModel$getHdExperienceReport$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1 $errorAction$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    final /* synthetic */ Function2 $successAction$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$getHdExperienceReport$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, Function2 function2, Function1 function1) {
        super(2, continuation);
        this.$resp$inlined = baseResp;
        this.$successAction$inlined = function2;
        this.$errorAction$inlined = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayerViewModel$getHdExperienceReport$2$invokeSuspend$$inlined$runOnMain$1 playerViewModel$getHdExperienceReport$2$invokeSuspend$$inlined$runOnMain$1 = new PlayerViewModel$getHdExperienceReport$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$resp$inlined, this.$successAction$inlined, this.$errorAction$inlined);
        playerViewModel$getHdExperienceReport$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return playerViewModel$getHdExperienceReport$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$getHdExperienceReport$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (this.$resp$inlined.isResponceOk()) {
            Function2 function2 = this.$successAction$inlined;
            if (function2 != null) {
                function2.invoke(Boxing.boxInt(((HdExperience) this.$resp$inlined.data).getExperience_end()), Boxing.boxInt(((HdExperience) this.$resp$inlined.data).getCode()));
            }
        } else {
            Function1 function1 = this.$errorAction$inlined;
            if (function1 != null) {
                function1.invoke(null);
            }
        }
        return Unit.a;
    }
}
