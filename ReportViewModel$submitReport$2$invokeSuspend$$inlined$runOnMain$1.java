package com.newleaf.app.android.victor.profile.report;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import defpackage.eu8;
import defpackage.fu8;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.report.ReportViewModel$submitReport$2$invokeSuspend$$inlined$runOnMain$1", f = "ReportViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class ReportViewModel$submitReport$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ eu8 $requestParam$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ fu8 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportViewModel$submitReport$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, fu8 fu8Var, eu8 eu8Var) {
        super(2, continuation);
        this.this$0 = fu8Var;
        this.$requestParam$inlined = eu8Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ReportViewModel$submitReport$2$invokeSuspend$$inlined$runOnMain$1 reportViewModel$submitReport$2$invokeSuspend$$inlined$runOnMain$1 = new ReportViewModel$submitReport$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$requestParam$inlined);
        reportViewModel$submitReport$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return reportViewModel$submitReport$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ReportViewModel$submitReport$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        fu8 fu8Var = this.this$0;
        fu8Var.n = false;
        fu8Var.m();
        this.this$0.k.setValue(UIStatus.STATE_HIDE_LOADING);
        Observable observable = LiveEventBus.get(EventBusConfigKt.EVENT_REPORT_SUCCESS, String.class);
        String str = this.$requestParam$inlined.g;
        if (str == null) {
            str = "";
        }
        observable.post(str);
        this.this$0.l.setValue(Boxing.boxBoolean(true));
        return Unit.a;
    }
}
