package com.newleaf.app.android.victor.profile.preference;

import com.newleaf.app.android.victor.base.UIStatus;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.preference.PreferencesViewModel$resetPreferenceData$2$invokeSuspend$$inlined$runOnMain$2", f = "PreferencesViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class PreferencesViewModel$resetPreferenceData$2$invokeSuspend$$inlined$runOnMain$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ List $newItems$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferencesViewModel$resetPreferenceData$2$invokeSuspend$$inlined$runOnMain$2(Continuation continuation, c cVar, List list) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$newItems$inlined = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PreferencesViewModel$resetPreferenceData$2$invokeSuspend$$inlined$runOnMain$2 preferencesViewModel$resetPreferenceData$2$invokeSuspend$$inlined$runOnMain$2 = new PreferencesViewModel$resetPreferenceData$2$invokeSuspend$$inlined$runOnMain$2(continuation, this.this$0, this.$newItems$inlined);
        preferencesViewModel$resetPreferenceData$2$invokeSuspend$$inlined$runOnMain$2.L$0 = obj;
        return preferencesViewModel$resetPreferenceData$2$invokeSuspend$$inlined$runOnMain$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PreferencesViewModel$resetPreferenceData$2$invokeSuspend$$inlined$runOnMain$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        this.this$0.n = false;
        List list = this.$newItems$inlined;
        if (list == null || !(!list.isEmpty())) {
            this.this$0.g.clear();
            this.this$0.j.setValue(Boxing.boxBoolean(false));
            this.this$0.k.setValue(Boxing.boxBoolean(false));
            this.this$0.f2278h.setValue(UIStatus.STATE_EMPTY_DATA);
        } else {
            this.this$0.g.setNewData(this.$newItems$inlined);
            this.this$0.m();
            this.this$0.l();
            this.this$0.f2278h.setValue(UIStatus.STATE_HIDE_LOADING);
        }
        this.this$0.f2279i.setValue(UIStatus.STATE_HIDE_DIALOG_LOADING);
        return Unit.a;
    }
}
