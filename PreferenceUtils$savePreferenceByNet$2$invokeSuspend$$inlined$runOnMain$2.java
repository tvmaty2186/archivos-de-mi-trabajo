package com.newleaf.app.android.victor.profile.preference;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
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
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.preference.PreferenceUtils$savePreferenceByNet$2$invokeSuspend$$inlined$runOnMain$2", f = "PreferenceUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class PreferenceUtils$savePreferenceByNet$2$invokeSuspend$$inlined$runOnMain$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1 $completeAction$inlined;
    final /* synthetic */ Boolean $isSendSuccessEvent$inlined;
    final /* synthetic */ BaseResp $response$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferenceUtils$savePreferenceByNet$2$invokeSuspend$$inlined$runOnMain$2(Continuation continuation, Boolean bool, BaseResp baseResp, Function1 function1) {
        super(2, continuation);
        this.$isSendSuccessEvent$inlined = bool;
        this.$response$inlined = baseResp;
        this.$completeAction$inlined = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PreferenceUtils$savePreferenceByNet$2$invokeSuspend$$inlined$runOnMain$2 preferenceUtils$savePreferenceByNet$2$invokeSuspend$$inlined$runOnMain$2 = new PreferenceUtils$savePreferenceByNet$2$invokeSuspend$$inlined$runOnMain$2(continuation, this.$isSendSuccessEvent$inlined, this.$response$inlined, this.$completeAction$inlined);
        preferenceUtils$savePreferenceByNet$2$invokeSuspend$$inlined$runOnMain$2.L$0 = obj;
        return preferenceUtils$savePreferenceByNet$2$invokeSuspend$$inlined$runOnMain$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PreferenceUtils$savePreferenceByNet$2$invokeSuspend$$inlined$runOnMain$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PreferenceSaveResp preferenceSaveResp;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (Intrinsics.b(this.$isSendSuccessEvent$inlined, Boxing.boxBoolean(true)) && (preferenceSaveResp = (PreferenceSaveResp) this.$response$inlined.data) != null && preferenceSaveResp.getHasChanged()) {
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_PREFERENCE_SAVE_SUCCESS).post(Boxing.boxBoolean(true));
        }
        Function1 function1 = this.$completeAction$inlined;
        if (function1 != null) {
            function1.invoke(this.$response$inlined);
        }
        return Unit.a;
    }
}
