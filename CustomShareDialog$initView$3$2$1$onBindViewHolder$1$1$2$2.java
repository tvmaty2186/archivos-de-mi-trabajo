package com.newleaf.app.android.victor.share.ui;

import androidx.lifecycle.Lifecycle$State;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import defpackage.b46;
import defpackage.j2b;
import defpackage.kd4;
import defpackage.lb0;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.share.ui.CustomShareDialog$initView$3$2$1$onBindViewHolder$1$1$2$2", f = "CustomShareDialog.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {TTAdConstant.MATE_IS_NULL_CODE}, m = "invokeSuspend", n = {"$this$withResumed$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, nl = {TTAdConstant.AD_ID_IS_NULL_CODE}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "Z$0"}, v = 2)
final class CustomShareDialog$initView$3$2$1$onBindViewHolder$1$1$2$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    final /* synthetic */ CustomShareDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomShareDialog$initView$3$2$1$onBindViewHolder$1$1$2$2(CustomShareDialog customShareDialog, Continuation<? super CustomShareDialog$initView$3$2$1$onBindViewHolder$1$1$2$2> continuation) {
        super(2, continuation);
        this.this$0 = customShareDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CustomShareDialog$initView$3$2$1$onBindViewHolder$1$1$2$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CustomShareDialog$initView$3$2$1$onBindViewHolder$1$1$2$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0062  */
    /* JADX WARN: Code duplicated, block: B:19:0x008f A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0<Unit> function0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            qr5 lifecycle = this.this$0.getLifecycle();
            lifecycle.getClass();
            final CustomShareDialog customShareDialog = this.this$0;
            Lifecycle$State lifecycle$State = Lifecycle$State.RESUMED;
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a.e;
            boolean zS = yg4Var.s(getContext());
            if (zS) {
                function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.share.ui.CustomShareDialog$initView$3$2$1$onBindViewHolder$1$1$2$2$invokeSuspend$$inlined$withResumed$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Unit invoke() {
                        customShareDialog.dismissAllowingStateLoss();
                        return Unit.a;
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycle);
                this.L$1 = SpillingKt.nullOutSpilledVariable(lifecycle);
                this.L$2 = SpillingKt.nullOutSpilledVariable(lifecycle$State);
                this.L$3 = SpillingKt.nullOutSpilledVariable(yg4Var);
                this.I$0 = 0;
                this.I$1 = 0;
                this.Z$0 = zS;
                this.label = 1;
                if (lb0.d0(lifecycle, lifecycle$State, zS, yg4Var, function0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (lifecycle.b() == Lifecycle$State.DESTROYED) {
                    kd4.a();
                    return null;
                }
                if (lifecycle.b().compareTo(lifecycle$State) >= 0) {
                    customShareDialog.dismissAllowingStateLoss();
                    Unit unit = Unit.a;
                } else {
                    function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.share.ui.CustomShareDialog$initView$3$2$1$onBindViewHolder$1$1$2$2$invokeSuspend$$inlined$withResumed$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Unit invoke() {
                            customShareDialog.dismissAllowingStateLoss();
                            return Unit.a;
                        }
                    };
                    this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycle);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(lifecycle);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(lifecycle$State);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(yg4Var);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.Z$0 = zS;
                    this.label = 1;
                    if (lb0.d0(lifecycle, lifecycle$State, zS, yg4Var, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
