package com.newleaf.app.android.victor.profile.setting.privacy;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import defpackage.d78;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rea;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.setting.privacy.PrivacySettingsDetailViewModel$setPrivacySettings$2$invokeSuspend$$inlined$runOnMain$1", f = "PrivacySettingsDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class PrivacySettingsDetailViewModel$setPrivacySettings$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0 $onSuccess$inlined;
    final /* synthetic */ int $type$inlined;
    final /* synthetic */ int $value$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ d78 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacySettingsDetailViewModel$setPrivacySettings$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, int i2, int i3, d78 d78Var, Function0 function0) {
        super(2, continuation);
        this.$type$inlined = i2;
        this.$value$inlined = i3;
        this.this$0 = d78Var;
        this.$onSuccess$inlined = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PrivacySettingsDetailViewModel$setPrivacySettings$2$invokeSuspend$$inlined$runOnMain$1 privacySettingsDetailViewModel$setPrivacySettings$2$invokeSuspend$$inlined$runOnMain$1 = new PrivacySettingsDetailViewModel$setPrivacySettings$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$type$inlined, this.$value$inlined, this.this$0, this.$onSuccess$inlined);
        privacySettingsDetailViewModel$setPrivacySettings$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return privacySettingsDetailViewModel$setPrivacySettings$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PrivacySettingsDetailViewModel$setPrivacySettings$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (this.$type$inlined == 1) {
            LiveEventBus.get(EventBusConfigKt.EVENT_LIBRARY_REFRESH_SYNC_DATA).post("");
            LiveEventBus.get(EventBusConfigKt.EVENT_HISTORY_PRIVACY_SWITCH_CHANGE).post(Boxing.boxBoolean(this.$value$inlined == 1));
        }
        this.this$0.f2598i.setValue(Boxing.boxBoolean(false));
        rea.g(R.string.settings_privacy_update_success_toast);
        this.$onSuccess$inlined.invoke();
        return Unit.a;
    }
}
